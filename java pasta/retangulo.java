import java.util.Scanner;

public class retangulo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("digite a largura do retangulo: ");
        double largura = input.nextDouble();
        System.out.print("Digite a altura do retangulo: ");
        Double altura = input.nextDouble();
        Double perimetro = 2 * (largura + altura);

        System.out.println("o perimetro do retangulo é: " + perimetro);
    }
}
