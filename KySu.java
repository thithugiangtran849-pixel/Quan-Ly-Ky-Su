
import java.util.Scanner;

public abstract class KySu {
    private int id;
    private String name;
    private int namSinh;
    private String trinhDo;
    private double luongCoBan;

    public KySu() {
    }

    public KySu(int id, String name, int namSinh,
            String trinhDo, double luongCoBan) {
        this.id = id;
        this.name = name;
        this.namSinh = namSinh;
        this.trinhDo = trinhDo;
        this.luongCoBan = luongCoBan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(int namSinh) {
        this.namSinh = namSinh;
    }

    public String getTrinhDo() {
        return trinhDo;
    }

    public void setTrinhDo(String trinhDo) {
        this.trinhDo = trinhDo;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ID: ");
        id = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap ho ten: ");
        name = sc.nextLine();

        System.out.print("Nhap nam sinh: ");
        namSinh = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap trinh do: ");
        trinhDo = sc.nextLine();

        System.out.print("Nhap luong co ban: ");
        luongCoBan = Double.parseDouble(sc.nextLine());
    }

    public void hienThongTin() {
        System.out.println(toString());
    }

    public abstract double tinhLuong();

    @Override
    public String toString() {
        return "ID: " + id
                + "\nHo ten: " + name
                + "\nNam sinh: " + namSinh
                + "\nTrinh do: " + trinhDo
                + "\nLuong co ban: " + luongCoBan;
    }
}
