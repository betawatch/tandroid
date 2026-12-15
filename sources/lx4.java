// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lx4 {
    public static final v23 k = new v23((byte) 21);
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

    public lx4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(lx4 lx4Var, lx4 lx4Var2) {
        long j = lx4Var.d;
        long j2 = lx4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = lx4Var.c;
        return z != lx4Var2.c ? z ? 1 : -1 : Integer.compare(lx4Var2.a, lx4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(lx4 lx4Var) {
        if (this.a != lx4Var.a || this.c != lx4Var.c || this.b != lx4Var.b || this.d != lx4Var.d || this.f != lx4Var.f || this.g != lx4Var.g || this.h != lx4Var.h || this.i != lx4Var.i || this.j != lx4Var.j) {
            return false;
        }
        String str = lx4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(lx4 lx4Var) {
        return this.a == lx4Var.a && this.c == lx4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
