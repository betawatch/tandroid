// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kv4 {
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

    public kv4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(kv4 kv4Var, kv4 kv4Var2) {
        long j = kv4Var.d;
        long j2 = kv4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = kv4Var.c;
        return z != kv4Var2.c ? z ? 1 : -1 : Integer.compare(kv4Var2.a, kv4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(kv4 kv4Var) {
        if (this.a != kv4Var.a || this.c != kv4Var.c || this.b != kv4Var.b || this.d != kv4Var.d || this.f != kv4Var.f || this.g != kv4Var.g || this.h != kv4Var.h || this.i != kv4Var.i || this.j != kv4Var.j) {
            return false;
        }
        String str = kv4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
