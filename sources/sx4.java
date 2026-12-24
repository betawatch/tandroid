// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sx4 {
    public static final t23 k = new t23((byte) 21);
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

    public sx4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(sx4 sx4Var, sx4 sx4Var2) {
        long j = sx4Var.d;
        long j2 = sx4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = sx4Var.c;
        return z != sx4Var2.c ? z ? 1 : -1 : Integer.compare(sx4Var2.a, sx4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(sx4 sx4Var) {
        if (this.a != sx4Var.a || this.c != sx4Var.c || this.b != sx4Var.b || this.d != sx4Var.d || this.f != sx4Var.f || this.g != sx4Var.g || this.h != sx4Var.h || this.i != sx4Var.i || this.j != sx4Var.j) {
            return false;
        }
        String str = sx4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(sx4 sx4Var) {
        return this.a == sx4Var.a && this.c == sx4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
