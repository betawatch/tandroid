// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s25 {
    public static final b53 k = new b53((byte) 21);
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

    public s25(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(s25 s25Var, s25 s25Var2) {
        long j = s25Var.d;
        long j2 = s25Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = s25Var.c;
        return z != s25Var2.c ? z ? 1 : -1 : Integer.compare(s25Var2.a, s25Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(s25 s25Var) {
        if (this.a != s25Var.a || this.c != s25Var.c || this.b != s25Var.b || this.d != s25Var.d || this.f != s25Var.f || this.g != s25Var.g || this.h != s25Var.h || this.i != s25Var.i || this.j != s25Var.j) {
            return false;
        }
        String str = s25Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(s25 s25Var) {
        return this.a == s25Var.a && this.c == s25Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
