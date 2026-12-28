// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oy4 {
    public static final a23 k = new a23((byte) 22);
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

    public oy4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(oy4 oy4Var, oy4 oy4Var2) {
        long j = oy4Var.d;
        long j2 = oy4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = oy4Var.c;
        return z != oy4Var2.c ? z ? 1 : -1 : Integer.compare(oy4Var2.a, oy4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(oy4 oy4Var) {
        if (this.a != oy4Var.a || this.c != oy4Var.c || this.b != oy4Var.b || this.d != oy4Var.d || this.f != oy4Var.f || this.g != oy4Var.g || this.h != oy4Var.h || this.i != oy4Var.i || this.j != oy4Var.j) {
            return false;
        }
        String str = oy4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(oy4 oy4Var) {
        return this.a == oy4Var.a && this.c == oy4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
