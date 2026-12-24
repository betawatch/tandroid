// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u25 {
    public static final d53 k = new d53((byte) 21);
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

    public u25(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(u25 u25Var, u25 u25Var2) {
        long j = u25Var.d;
        long j2 = u25Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = u25Var.c;
        return z != u25Var2.c ? z ? 1 : -1 : Integer.compare(u25Var2.a, u25Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(u25 u25Var) {
        if (this.a != u25Var.a || this.c != u25Var.c || this.b != u25Var.b || this.d != u25Var.d || this.f != u25Var.f || this.g != u25Var.g || this.h != u25Var.h || this.i != u25Var.i || this.j != u25Var.j) {
            return false;
        }
        String str = u25Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(u25 u25Var) {
        return this.a == u25Var.a && this.c == u25Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
