// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nw4 {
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

    public nw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(nw4 nw4Var, nw4 nw4Var2) {
        long j = nw4Var.d;
        long j2 = nw4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = nw4Var.c;
        return z != nw4Var2.c ? z ? 1 : -1 : Integer.compare(nw4Var2.a, nw4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(nw4 nw4Var) {
        if (this.a != nw4Var.a || this.c != nw4Var.c || this.b != nw4Var.b || this.d != nw4Var.d || this.f != nw4Var.f || this.g != nw4Var.g || this.h != nw4Var.h || this.i != nw4Var.i || this.j != nw4Var.j) {
            return false;
        }
        String str = nw4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
