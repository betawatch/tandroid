// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class s57 {
    public static final s57 i = new s57(new r57());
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

    public s57(r57 r57Var) {
        this.a = swc.n0(r57Var.a);
        this.c = swc.n0(r57Var.b);
        this.b = r57Var.a;
        this.d = r57Var.b;
        this.e = r57Var.c;
        this.f = r57Var.d;
        this.g = r57Var.e;
        this.h = r57Var.f;
    }

    public final r57 a() {
        r57 r57Var = new r57();
        r57Var.a = this.b;
        r57Var.b = this.d;
        r57Var.c = this.e;
        r57Var.d = this.f;
        r57Var.e = this.g;
        r57Var.f = this.h;
        return r57Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s57)) {
            return false;
        }
        s57 s57Var = (s57) obj;
        return this.b == s57Var.b && this.d == s57Var.d && this.e == s57Var.e && this.f == s57Var.f && this.g == s57Var.g && this.h == s57Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
