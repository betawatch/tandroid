// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sw4 {
    public static final g23 k = new g23(21);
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

    public sw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(sw4 sw4Var, sw4 sw4Var2) {
        long j = sw4Var.d;
        long j2 = sw4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = sw4Var.c;
        return z != sw4Var2.c ? z ? 1 : -1 : Integer.compare(sw4Var2.a, sw4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(sw4 sw4Var) {
        if (this.a != sw4Var.a || this.c != sw4Var.c || this.b != sw4Var.b || this.d != sw4Var.d || this.f != sw4Var.f || this.g != sw4Var.g || this.h != sw4Var.h || this.i != sw4Var.i || this.j != sw4Var.j) {
            return false;
        }
        String str = sw4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
