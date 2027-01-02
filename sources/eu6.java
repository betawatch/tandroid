// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class eu6 {
    public static final eu6 i = new eu6(new du6());
    public static final String j = "0";
    public static final String k = "1";
    public static final String l = "2";
    public static final String m = "3";
    public static final String n = "4";
    public static final String o = "5";
    public static final String p = "6";
    public static final String q = "7";
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public eu6(du6 du6Var) {
        this.a = ojf.n0(du6Var.a);
        this.c = ojf.n0(du6Var.b);
        this.b = du6Var.a;
        this.d = du6Var.b;
        this.e = du6Var.c;
        this.f = du6Var.d;
        this.g = du6Var.e;
        this.h = du6Var.f;
    }

    public final du6 a() {
        du6 du6Var = new du6();
        du6Var.a = this.b;
        du6Var.b = this.d;
        du6Var.c = this.e;
        du6Var.d = this.f;
        du6Var.e = this.g;
        du6Var.f = this.h;
        return du6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu6)) {
            return false;
        }
        eu6 eu6Var = (eu6) obj;
        return this.b == eu6Var.b && this.d == eu6Var.d && this.e == eu6Var.e && this.f == eu6Var.f && this.g == eu6Var.g && this.h == eu6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
