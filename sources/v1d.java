// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class v1d implements u1d {
    public final n94 a;
    public final a7c b;
    public final bt9 c;
    public final kq4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public v1d(n94 n94Var, a7c a7cVar, bt9 bt9Var, String str, int i) {
        this.a = n94Var;
        this.b = a7cVar;
        this.c = bt9Var;
        int i2 = bt9Var.a;
        int i3 = bt9Var.b;
        int i4 = (bt9Var.d * i2) / 8;
        int i5 = bt9Var.c;
        if (i5 != i4) {
            throw p28.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        jq4 jq4Var = new jq4();
        jq4Var.r = pj7.n("audio/wav");
        jq4Var.s = pj7.n(str);
        jq4Var.i = i7;
        jq4Var.j = i7;
        jq4Var.t = max;
        jq4Var.M = i2;
        int i8 = bt9Var.e;
        jq4Var.N = i8 == 0 ? -1 : i8 << 2;
        jq4Var.O = i3;
        jq4Var.P = i;
        this.d = new kq4(jq4Var);
    }

    @Override // u1d
    public final boolean a(ic3 ic3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(ic3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        bt9 bt9Var = this.c;
        int i3 = bt9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = bt9Var.b;
            String str = jhc.a;
            long b0 = j3 + jhc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // u1d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // u1d
    public final void c(int i, long j) {
        y1d y1dVar = new y1d(this.c, 1, i, j);
        this.a.f0(y1dVar);
        kq4 kq4Var = this.d;
        a7c a7cVar = this.b;
        a7cVar.g(kq4Var);
        a7cVar.d(y1dVar.e);
    }
}
