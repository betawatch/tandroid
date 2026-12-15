// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ix4 {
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

    public ix4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(ix4 ix4Var, ix4 ix4Var2) {
        long j = ix4Var.d;
        long j2 = ix4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = ix4Var.c;
        return z != ix4Var2.c ? z ? 1 : -1 : Integer.compare(ix4Var2.a, ix4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(ix4 ix4Var) {
        if (this.a != ix4Var.a || this.c != ix4Var.c || this.b != ix4Var.b || this.d != ix4Var.d || this.f != ix4Var.f || this.g != ix4Var.g || this.h != ix4Var.h || this.i != ix4Var.i || this.j != ix4Var.j) {
            return false;
        }
        String str = ix4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(ix4 ix4Var) {
        return this.a == ix4Var.a && this.c == ix4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
