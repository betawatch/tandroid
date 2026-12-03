// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dw4 {
    public static final b23 k = new b23(21);
    public final int a;
    public final int b;
    public final boolean c;
    public final long d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;

    public dw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = j;
        this.e = str;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = j2;
    }

    public static int a(dw4 dw4Var, dw4 dw4Var2) {
        long j = dw4Var.d;
        long j2 = dw4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = dw4Var.c;
        return z != dw4Var2.c ? z ? 1 : -1 : Integer.compare(dw4Var2.a, dw4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(dw4 dw4Var) {
        if (this.a != dw4Var.a || this.c != dw4Var.c || this.b != dw4Var.b || this.d != dw4Var.d || this.f != dw4Var.f || this.g != dw4Var.g || this.h != dw4Var.h || this.i != dw4Var.i || this.j != dw4Var.j) {
            return false;
        }
        String str = dw4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
