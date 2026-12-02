// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ew4 {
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

    public ew4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(ew4 ew4Var, ew4 ew4Var2) {
        long j = ew4Var.d;
        long j2 = ew4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = ew4Var.c;
        return z != ew4Var2.c ? z ? 1 : -1 : Integer.compare(ew4Var2.a, ew4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(ew4 ew4Var) {
        if (this.a != ew4Var.a || this.c != ew4Var.c || this.b != ew4Var.b || this.d != ew4Var.d || this.f != ew4Var.f || this.g != ew4Var.g || this.h != ew4Var.h || this.i != ew4Var.i || this.j != ew4Var.j) {
            return false;
        }
        String str = ew4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
