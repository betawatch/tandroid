// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class h67 {
    public static final h67 i = new h67(new g67());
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

    public h67(g67 g67Var) {
        this.a = ayc.n0(g67Var.a);
        this.c = ayc.n0(g67Var.b);
        this.b = g67Var.a;
        this.d = g67Var.b;
        this.e = g67Var.c;
        this.f = g67Var.d;
        this.g = g67Var.e;
        this.h = g67Var.f;
    }

    public final g67 a() {
        g67 g67Var = new g67();
        g67Var.a = this.b;
        g67Var.b = this.d;
        g67Var.c = this.e;
        g67Var.d = this.f;
        g67Var.e = this.g;
        g67Var.f = this.h;
        return g67Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h67)) {
            return false;
        }
        h67 h67Var = (h67) obj;
        return this.b == h67Var.b && this.d == h67Var.d && this.e == h67Var.e && this.f == h67Var.f && this.g == h67Var.g && this.h == h67Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
