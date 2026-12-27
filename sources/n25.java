// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n25 {
    public static final u43 k = new u43((byte) 21);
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

    public n25(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(n25 n25Var, n25 n25Var2) {
        long j = n25Var.d;
        long j2 = n25Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = n25Var.c;
        return z != n25Var2.c ? z ? 1 : -1 : Integer.compare(n25Var2.a, n25Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(n25 n25Var) {
        if (this.a != n25Var.a || this.c != n25Var.c || this.b != n25Var.b || this.d != n25Var.d || this.f != n25Var.f || this.g != n25Var.g || this.h != n25Var.h || this.i != n25Var.i || this.j != n25Var.j) {
            return false;
        }
        String str = n25Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(n25 n25Var) {
        return this.a == n25Var.a && this.c == n25Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
