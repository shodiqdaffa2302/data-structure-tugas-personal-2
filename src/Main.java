import java.util.Scanner;

class Mahasiswa {
    String nim;
    String nama;
    String jurusan;
    Mahasiswa next;

    public Mahasiswa(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.next = null;
    }
}

class SingleLinkedList {
    private Mahasiswa head;
    private int size = 0;
    private final int MAX_DATA = 5;

    public boolean isFull() {
        return size >= MAX_DATA;
    }

    public void push(String nim, String nama, String jurusan) {
        if (isFull()) {
            System.out.println("Data sudah mencapai batas maksimum (5 data).");
            return;
        }

        Mahasiswa newNode = new Mahasiswa(nim, nama, jurusan);
        newNode.next = head;
        head = newNode;
        size++;
        System.out.println("Data mahasiswa berhasil ditambahkan.");
    }

    public void popAll() {
        head = null;
        size = 0;
        System.out.println("Semua data mahasiswa berhasil dihapus.");
    }

    public void displaySorted() {
        if (head == null) {
            System.out.println("Tidak ada data mahasiswa.");
            return;
        }

        for (Mahasiswa i = head; i != null; i = i.next) {
            for (Mahasiswa j = i.next; j != null; j = j.next) {
                if (i.nim.compareTo(j.nim) > 0) {
                    // Swap data, bukan node
                    String tempNim = i.nim;
                    String tempNama = i.nama;
                    String tempJurusan = i.jurusan;

                    i.nim = j.nim;
                    i.nama = j.nama;
                    i.jurusan = j.jurusan;

                    j.nim = tempNim;
                    j.nama = tempNama;
                    j.jurusan = tempJurusan;
                }
            }
        }

        System.out.println("\nDaftar Mahasiswa (Sorted by NIM)");
        System.out.println("---------------------------------");
        Mahasiswa current = head;
        while (current != null) {
            System.out.println("NIM     : " + current.nim);
            System.out.println("Nama    : " + current.nama);
            System.out.println("Jurusan : " + current.jurusan);
            System.out.println("---------------------------------");
            current = current.next;
        }
    }
}

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static SingleLinkedList list = new SingleLinkedList();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = getIntInput("Pilih menu: ");

            switch (choice) {
                case 1:
                    inputMahasiswa();
                    break;
                case 2:
                    list.displaySorted();
                    break;
                case 3:
                    list.popAll();
                    break;
                case 4:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n=== MENU DATABASE MAHASISWA ===");
        System.out.println("1. Push Data Mahasiswa");
        System.out.println("2. Tampilkan Data Mahasiswa (Sorted by NIM)");
        System.out.println("3. Pop Semua Data Mahasiswa");
        System.out.println("4. Keluar");
    }

    private static void inputMahasiswa() {
        if (list.isFull()) {
            System.out.println("Tidak dapat menambah data. Kapasitas penuh.");
            return;
        }

        String nim;
        while (true) {
            System.out.print("Masukkan NIM (max 10 angka): ");
            nim = scanner.nextLine();
            if (nim.matches("\\d{1,10}")) break;
            System.out.println("NIM tidak valid.");
        }

        String nama;
        while (true) {
            System.out.print("Masukkan Nama (max 30 karakter): ");
            nama = scanner.nextLine();
            if (nama.length() <= 30 && !nama.isEmpty()) break;
            System.out.println("Nama tidak valid.");
        }

        String jurusan;
        while (true) {
            System.out.print("Masukkan Jurusan (max 50 karakter): ");
            jurusan = scanner.nextLine();
            if (jurusan.length() <= 50 && !jurusan.isEmpty()) break;
            System.out.println("Jurusan tidak valid.");
        }

        list.push(nim, nama, jurusan);
    }

    private static int getIntInput(String message) {
        int input;
        while (true) {
            try {
                System.out.print(message);
                input = Integer.parseInt(scanner.nextLine());
                return input;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }
}
