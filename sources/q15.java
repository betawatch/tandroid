// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q15 {
    public static final a43 k = new a43((byte) 21);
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

    public q15(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(q15 q15Var, q15 q15Var2) {
        long j = q15Var.d;
        long j2 = q15Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = q15Var.c;
        return z != q15Var2.c ? z ? 1 : -1 : Integer.compare(q15Var2.a, q15Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(q15 q15Var) {
        if (this.a != q15Var.a || this.c != q15Var.c || this.b != q15Var.b || this.d != q15Var.d || this.f != q15Var.f || this.g != q15Var.g || this.h != q15Var.h || this.i != q15Var.i || this.j != q15Var.j) {
            return false;
        }
        String str = q15Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(q15 q15Var) {
        return this.a == q15Var.a && this.c == q15Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
