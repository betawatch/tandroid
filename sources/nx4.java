// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nx4 {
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

    public nx4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(nx4 nx4Var, nx4 nx4Var2) {
        long j = nx4Var.d;
        long j2 = nx4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = nx4Var.c;
        return z != nx4Var2.c ? z ? 1 : -1 : Integer.compare(nx4Var2.a, nx4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(nx4 nx4Var) {
        if (this.a != nx4Var.a || this.c != nx4Var.c || this.b != nx4Var.b || this.d != nx4Var.d || this.f != nx4Var.f || this.g != nx4Var.g || this.h != nx4Var.h || this.i != nx4Var.i || this.j != nx4Var.j) {
            return false;
        }
        String str = nx4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(nx4 nx4Var) {
        return this.a == nx4Var.a && this.c == nx4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
