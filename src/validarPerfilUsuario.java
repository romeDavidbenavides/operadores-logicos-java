
import java.util.Scanner;
public class validarPerfilUsuario {
    public static void numero1() {
        Scanner valores=new Scanner(System.in);
        System.out.println("ingresa tu nombre");
        String nombre=valores.nextLine();
        System.out.println("ingresa tu edad");
        int edad=valores.nextInt();
        System.out.println(" tu Saldo  de Cuenta");
        double saldo=valores.nextDouble();
        System.out.println("ya eres premium?");
        boolean premium=valores.nextBoolean();
        System.out.println("BIENVENIDO:  "+nombre);
        System.out.println("TU EDAD ES:: "+edad);
        System.out.println("TU SALDO:  "+saldo);
        System.out.println("TU USUARIO ES PREMIUN?  marca true para SI false para NO "+premium);
        valores.close();


        boolean exclusivo=(edad>=18) && premium;
        System.out.println("el usuario tiene acceso exclusivo  "+exclusivo);
        boolean calificaPromocion = (saldo > 1000) || (edad < 25);
        System.out.println("califica para promocion: " + calificaPromocion);
        boolean perfilIncompleto = (saldo == 0) || (!nombre.equals("invitado"));
        System.out.println("perfil incompleto: " + perfilIncompleto);
        boolean perfilActivoTotal = (!perfilIncompleto) && (exclusivo || calificaPromocion);
        System.out.println("perfil activo total: " + perfilActivoTotal);
    }


}
