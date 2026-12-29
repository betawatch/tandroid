// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class py4 {
    public static final b23 k = new b23(22);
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

    public py4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(py4 py4Var, py4 py4Var2) {
        long j = py4Var.d;
        long j2 = py4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = py4Var.c;
        return z != py4Var2.c ? z ? 1 : -1 : Integer.compare(py4Var2.a, py4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(py4 py4Var) {
        if (this.a != py4Var.a || this.c != py4Var.c || this.b != py4Var.b || this.d != py4Var.d || this.f != py4Var.f || this.g != py4Var.g || this.h != py4Var.h || this.i != py4Var.i || this.j != py4Var.j) {
            return false;
        }
        String str = py4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(py4 py4Var) {
        return this.a == py4Var.a && this.c == py4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
