// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class a67 {
    public static final a67 i = new a67(new z57());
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

    public a67(z57 z57Var) {
        this.a = ghe.n0(z57Var.a);
        this.c = ghe.n0(z57Var.b);
        this.b = z57Var.a;
        this.d = z57Var.b;
        this.e = z57Var.c;
        this.f = z57Var.d;
        this.g = z57Var.e;
        this.h = z57Var.f;
    }

    public final z57 a() {
        z57 z57Var = new z57();
        z57Var.a = this.b;
        z57Var.b = this.d;
        z57Var.c = this.e;
        z57Var.d = this.f;
        z57Var.e = this.g;
        z57Var.f = this.h;
        return z57Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a67)) {
            return false;
        }
        a67 a67Var = (a67) obj;
        return this.b == a67Var.b && this.d == a67Var.d && this.e == a67Var.e && this.f == a67Var.f && this.g == a67Var.g && this.h == a67Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
