// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kx4 {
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

    public kx4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(kx4 kx4Var, kx4 kx4Var2) {
        long j = kx4Var.d;
        long j2 = kx4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = kx4Var.c;
        return z != kx4Var2.c ? z ? 1 : -1 : Integer.compare(kx4Var2.a, kx4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(kx4 kx4Var) {
        if (this.a != kx4Var.a || this.c != kx4Var.c || this.b != kx4Var.b || this.d != kx4Var.d || this.f != kx4Var.f || this.g != kx4Var.g || this.h != kx4Var.h || this.i != kx4Var.i || this.j != kx4Var.j) {
            return false;
        }
        String str = kx4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(kx4 kx4Var) {
        return this.a == kx4Var.a && this.c == kx4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
