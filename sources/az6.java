// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class az6 {
    public static final az6 i = new az6(new zy6());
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

    public az6(zy6 zy6Var) {
        this.a = pmc.i0(zy6Var.a);
        this.c = pmc.i0(zy6Var.b);
        this.b = zy6Var.a;
        this.d = zy6Var.b;
        this.e = zy6Var.c;
        this.f = zy6Var.d;
        this.g = zy6Var.e;
        this.h = zy6Var.f;
    }

    public final zy6 a() {
        zy6 zy6Var = new zy6();
        zy6Var.a = this.b;
        zy6Var.b = this.d;
        zy6Var.c = this.e;
        zy6Var.d = this.f;
        zy6Var.e = this.g;
        zy6Var.f = this.h;
        return zy6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof az6)) {
            return false;
        }
        az6 az6Var = (az6) obj;
        return this.b == az6Var.b && this.d == az6Var.d && this.e == az6Var.e && this.f == az6Var.f && this.g == az6Var.g && this.h == az6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
