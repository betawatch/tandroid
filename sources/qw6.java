// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class qw6 {
    public static final qw6 i = new qw6(new pw6());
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

    public qw6(pw6 pw6Var) {
        this.a = gic.i0(pw6Var.a);
        this.c = gic.i0(pw6Var.b);
        this.b = pw6Var.a;
        this.d = pw6Var.b;
        this.e = pw6Var.c;
        this.f = pw6Var.d;
        this.g = pw6Var.e;
        this.h = pw6Var.f;
    }

    public final pw6 a() {
        pw6 pw6Var = new pw6();
        pw6Var.a = this.b;
        pw6Var.b = this.d;
        pw6Var.c = this.e;
        pw6Var.d = this.f;
        pw6Var.e = this.g;
        pw6Var.f = this.h;
        return pw6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw6)) {
            return false;
        }
        qw6 qw6Var = (qw6) obj;
        return this.b == qw6Var.b && this.d == qw6Var.d && this.e == qw6Var.e && this.f == qw6Var.f && this.g == qw6Var.g && this.h == qw6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
