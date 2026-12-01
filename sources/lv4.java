// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lv4 {
    public static final i13 k = new i13(21);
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

    public lv4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(lv4 lv4Var, lv4 lv4Var2) {
        long j = lv4Var.d;
        long j2 = lv4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = lv4Var.c;
        return z != lv4Var2.c ? z ? 1 : -1 : Integer.compare(lv4Var2.a, lv4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(lv4 lv4Var) {
        if (this.a != lv4Var.a || this.c != lv4Var.c || this.b != lv4Var.b || this.d != lv4Var.d || this.f != lv4Var.f || this.g != lv4Var.g || this.h != lv4Var.h || this.i != lv4Var.i || this.j != lv4Var.j) {
            return false;
        }
        String str = lv4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
