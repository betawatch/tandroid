// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ix6 {
    public static final ix6 i = new ix6(new hx6());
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

    public ix6(hx6 hx6Var) {
        this.a = dkc.i0(hx6Var.a);
        this.c = dkc.i0(hx6Var.b);
        this.b = hx6Var.a;
        this.d = hx6Var.b;
        this.e = hx6Var.c;
        this.f = hx6Var.d;
        this.g = hx6Var.e;
        this.h = hx6Var.f;
    }

    public final hx6 a() {
        hx6 hx6Var = new hx6();
        hx6Var.a = this.b;
        hx6Var.b = this.d;
        hx6Var.c = this.e;
        hx6Var.d = this.f;
        hx6Var.e = this.g;
        hx6Var.f = this.h;
        return hx6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix6)) {
            return false;
        }
        ix6 ix6Var = (ix6) obj;
        return this.b == ix6Var.b && this.d == ix6Var.d && this.e == ix6Var.e && this.f == ix6Var.f && this.g == ix6Var.g && this.h == ix6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
