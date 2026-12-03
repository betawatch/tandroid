// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class rw6 {
    public static final rw6 i = new rw6(new qw6());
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

    public rw6(qw6 qw6Var) {
        this.a = hic.i0(qw6Var.a);
        this.c = hic.i0(qw6Var.b);
        this.b = qw6Var.a;
        this.d = qw6Var.b;
        this.e = qw6Var.c;
        this.f = qw6Var.d;
        this.g = qw6Var.e;
        this.h = qw6Var.f;
    }

    public final qw6 a() {
        qw6 qw6Var = new qw6();
        qw6Var.a = this.b;
        qw6Var.b = this.d;
        qw6Var.c = this.e;
        qw6Var.d = this.f;
        qw6Var.e = this.g;
        qw6Var.f = this.h;
        return qw6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rw6)) {
            return false;
        }
        rw6 rw6Var = (rw6) obj;
        return this.b == rw6Var.b && this.d == rw6Var.d && this.e == rw6Var.e && this.f == rw6Var.f && this.g == rw6Var.g && this.h == rw6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
