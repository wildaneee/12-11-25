import java.util.Scanner;

public class MatriksScanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input ukuran matriks (baris dan kolom)
        System.out.print("Masukkan jumlah baris matriks: ");
        int baris = scanner.nextInt();
        System.out.print("Masukkan jumlah kolom matriks: ");
        int kolom = scanner.nextInt();
        
        // Inisialisasi matriks A, B, dan hasil
        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasil = new int[baris][kolom];
        
        // Input elemen matriks A
        System.out.println("Masukkan elemen matriks A:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                matriksA[i][j] = scanner.nextInt();
            }
        }
        System.out.println("Masukkan elemen matriks B:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                matriksB[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Elemen Matriks A : ");
        for (int i = 0; i < matriksA.length; i++){
            for (int j = 0; j < matriksA[i].length; j++){
                System.out.print(matriksA[i][j] + " ");
    }
            System.out.println("");
        }

        System.out.println("Elemen Matriks B : ");
        for (int i = 0; i < matriksB.length; i++){
            for (int j = 0; j < matriksB[i].length; j++){
                System.out.print(matriksB[i][j] + " ");
            }
            System.out.println("");
        }

        for (int i = 0; i < baris;i++){
            for(int j = 0; j < kolom;j++){
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }

        System.out.println("Hasil Penjumlahan : ");
        for (int i = 0; i < baris; i++){
            for (int j=0; j < kolom; j++){
                System.out.print(hasil[i][j] + " ");
            }
            System.out.println("");
        }
}

}
