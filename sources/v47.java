// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class v47 {
    public static final v47 i = new v47(new u47());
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

    public v47(u47 u47Var) {
        this.a = ovc.n0(u47Var.a);
        this.c = ovc.n0(u47Var.b);
        this.b = u47Var.a;
        this.d = u47Var.b;
        this.e = u47Var.c;
        this.f = u47Var.d;
        this.g = u47Var.e;
        this.h = u47Var.f;
    }

    public final u47 a() {
        u47 u47Var = new u47();
        u47Var.a = this.b;
        u47Var.b = this.d;
        u47Var.c = this.e;
        u47Var.d = this.f;
        u47Var.e = this.g;
        u47Var.f = this.h;
        return u47Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v47)) {
            return false;
        }
        v47 v47Var = (v47) obj;
        return this.b == v47Var.b && this.d == v47Var.d && this.e == v47Var.e && this.f == v47Var.f && this.g == v47Var.g && this.h == v47Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
