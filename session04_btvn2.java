import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class session04_btvn2 {
    public static void main(String[] args) {
        // Tao may nhap
        Scanner sc = new Scanner(System.in);

        // Khoi tao mang
        System.out.println("Nhap kich thuoc cua mang: ");
        int size = Integer.parseInt(sc.nextLine());
        int[] array = new int[size];

        System.out.println("Nhap cac phan tu cua mang: ");
        for (int i = 0; i<array.length; i++){
            System.out.print("");
            array[i] = Integer.parseInt(sc.nextLine());
        }

        // Tinh tong cac phan tu co trong mang
        int sum = 0;
        for (int i =0; i<array.length; i++){
            sum = sum + array[i];
        }
        System.out.printf("Tong cac phan tu trong mang la: %d", sum);

        // Dong may nhap
        sc.close();

    }
}