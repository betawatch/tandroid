// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fw4 {
    public static final c23 k = new c23(21);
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

    public fw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(fw4 fw4Var, fw4 fw4Var2) {
        long j = fw4Var.d;
        long j2 = fw4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = fw4Var.c;
        return z != fw4Var2.c ? z ? 1 : -1 : Integer.compare(fw4Var2.a, fw4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(fw4 fw4Var) {
        if (this.a != fw4Var.a || this.c != fw4Var.c || this.b != fw4Var.b || this.d != fw4Var.d || this.f != fw4Var.f || this.g != fw4Var.g || this.h != fw4Var.h || this.i != fw4Var.i || this.j != fw4Var.j) {
            return false;
        }
        String str = fw4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
