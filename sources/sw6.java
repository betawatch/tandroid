// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class sw6 {
    public static final sw6 i = new sw6(new rw6());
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

    public sw6(rw6 rw6Var) {
        this.a = hic.i0(rw6Var.a);
        this.c = hic.i0(rw6Var.b);
        this.b = rw6Var.a;
        this.d = rw6Var.b;
        this.e = rw6Var.c;
        this.f = rw6Var.d;
        this.g = rw6Var.e;
        this.h = rw6Var.f;
    }

    public final rw6 a() {
        rw6 rw6Var = new rw6();
        rw6Var.a = this.b;
        rw6Var.b = this.d;
        rw6Var.c = this.e;
        rw6Var.d = this.f;
        rw6Var.e = this.g;
        rw6Var.f = this.h;
        return rw6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw6)) {
            return false;
        }
        sw6 sw6Var = (sw6) obj;
        return this.b == sw6Var.b && this.d == sw6Var.d && this.e == sw6Var.e && this.f == sw6Var.f && this.g == sw6Var.g && this.h == sw6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
