// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class m57 {
    public static final m57 i = new m57(new l57());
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

    public m57(l57 l57Var) {
        this.a = ufe.n0(l57Var.a);
        this.c = ufe.n0(l57Var.b);
        this.b = l57Var.a;
        this.d = l57Var.b;
        this.e = l57Var.c;
        this.f = l57Var.d;
        this.g = l57Var.e;
        this.h = l57Var.f;
    }

    public final l57 a() {
        l57 l57Var = new l57();
        l57Var.a = this.b;
        l57Var.b = this.d;
        l57Var.c = this.e;
        l57Var.d = this.f;
        l57Var.e = this.g;
        l57Var.f = this.h;
        return l57Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m57)) {
            return false;
        }
        m57 m57Var = (m57) obj;
        return this.b == m57Var.b && this.d == m57Var.d && this.e == m57Var.e && this.f == m57Var.f && this.g == m57Var.g && this.h == m57Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
