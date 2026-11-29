// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class su6 {
    public static final su6 i = new su6(new ru6());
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

    public su6(ru6 ru6Var) {
        this.a = ifc.i0(ru6Var.a);
        this.c = ifc.i0(ru6Var.b);
        this.b = ru6Var.a;
        this.d = ru6Var.b;
        this.e = ru6Var.c;
        this.f = ru6Var.d;
        this.g = ru6Var.e;
        this.h = ru6Var.f;
    }

    public final ru6 a() {
        ru6 ru6Var = new ru6();
        ru6Var.a = this.b;
        ru6Var.b = this.d;
        ru6Var.c = this.e;
        ru6Var.d = this.f;
        ru6Var.e = this.g;
        ru6Var.f = this.h;
        return ru6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su6)) {
            return false;
        }
        su6 su6Var = (su6) obj;
        return this.b == su6Var.b && this.d == su6Var.d && this.e == su6Var.e && this.f == su6Var.f && this.g == su6Var.g && this.h == su6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
