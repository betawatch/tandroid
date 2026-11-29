// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ou4 {
    public static final k13 k = new k13(21);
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

    public ou4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(ou4 ou4Var, ou4 ou4Var2) {
        long j = ou4Var.d;
        long j2 = ou4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = ou4Var.c;
        return z != ou4Var2.c ? z ? 1 : -1 : Integer.compare(ou4Var2.a, ou4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(ou4 ou4Var) {
        if (this.a != ou4Var.a || this.c != ou4Var.c || this.b != ou4Var.b || this.d != ou4Var.d || this.f != ou4Var.f || this.g != ou4Var.g || this.h != ou4Var.h || this.i != ou4Var.i || this.j != ou4Var.j) {
            return false;
        }
        String str = ou4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
