// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class by6 {
    public static final by6 i = new by6(new ay6());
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

    public by6(ay6 ay6Var) {
        this.a = nkc.i0(ay6Var.a);
        this.c = nkc.i0(ay6Var.b);
        this.b = ay6Var.a;
        this.d = ay6Var.b;
        this.e = ay6Var.c;
        this.f = ay6Var.d;
        this.g = ay6Var.e;
        this.h = ay6Var.f;
    }

    public final ay6 a() {
        ay6 ay6Var = new ay6();
        ay6Var.a = this.b;
        ay6Var.b = this.d;
        ay6Var.c = this.e;
        ay6Var.d = this.f;
        ay6Var.e = this.g;
        ay6Var.f = this.h;
        return ay6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof by6)) {
            return false;
        }
        by6 by6Var = (by6) obj;
        return this.b == by6Var.b && this.d == by6Var.d && this.e == by6Var.e && this.f == by6Var.f && this.g == by6Var.g && this.h == by6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
