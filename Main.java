import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите A: ");
        int A = scanner.nextInt();
        System.out.print("Введите B: ");
        int B = scanner.nextInt();
        System.out.print("Введите C: ");
        int C = scanner.nextInt();
        System.out.println("Исходные значения: A = " + A + ", B = " + B + ", C = " + C);
        A = A + B + C;   
        B = A - (B + C); 
        C = A - (B + C); 
        A = A - (B + C); 
        System.out.println("После обмена: A = " + A + ", B = " + B + ", C = " + C);
    }
}