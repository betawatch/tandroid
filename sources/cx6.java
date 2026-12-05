// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class cx6 {
    public static final cx6 i = new cx6(new bx6());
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

    public cx6(bx6 bx6Var) {
        this.a = wjc.i0(bx6Var.a);
        this.c = wjc.i0(bx6Var.b);
        this.b = bx6Var.a;
        this.d = bx6Var.b;
        this.e = bx6Var.c;
        this.f = bx6Var.d;
        this.g = bx6Var.e;
        this.h = bx6Var.f;
    }

    public final bx6 a() {
        bx6 bx6Var = new bx6();
        bx6Var.a = this.b;
        bx6Var.b = this.d;
        bx6Var.c = this.e;
        bx6Var.d = this.f;
        bx6Var.e = this.g;
        bx6Var.f = this.h;
        return bx6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx6)) {
            return false;
        }
        cx6 cx6Var = (cx6) obj;
        return this.b == cx6Var.b && this.d == cx6Var.d && this.e == cx6Var.e && this.f == cx6Var.f && this.g == cx6Var.g && this.h == cx6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
