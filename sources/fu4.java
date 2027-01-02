// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fu4 {
    public static final mz2 k = new mz2(22);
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

    public fu4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(fu4 fu4Var, fu4 fu4Var2) {
        long j = fu4Var.d;
        long j2 = fu4Var2.d;
        if (j != j2) {
            return j > j2 ? -1 : 1;
        }
        boolean z = fu4Var.c;
        return z != fu4Var2.c ? z ? 1 : -1 : Integer.compare(fu4Var2.a, fu4Var.a);
    }

    public final long b() {
        return (this.c ? 4294967296L : 0L) | (this.a & 4294967295L);
    }

    public final boolean c(fu4 fu4Var) {
        if (this.a != fu4Var.a || this.c != fu4Var.c || this.b != fu4Var.b || this.d != fu4Var.d || this.f != fu4Var.f || this.g != fu4Var.g || this.h != fu4Var.h || this.i != fu4Var.i || this.j != fu4Var.j) {
            return false;
        }
        String str = fu4Var.e;
        String str2 = this.e;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final boolean d(fu4 fu4Var) {
        return this.a == fu4Var.a && this.c == fu4Var.c;
    }

    public final String toString() {
        return (this.c ? "v" : "p") + this.a + "@" + this.d;
    }
}
