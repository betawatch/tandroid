// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class v2d implements u2d {
    public final ha4 a;
    public final v7c b;
    public final st9 c;
    public final er4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public v2d(ha4 ha4Var, v7c v7cVar, st9 st9Var, String str, int i) {
        this.a = ha4Var;
        this.b = v7cVar;
        this.c = st9Var;
        int i2 = st9Var.a;
        int i3 = st9Var.b;
        int i4 = (st9Var.d * i2) / 8;
        int i5 = st9Var.c;
        if (i5 != i4) {
            throw g38.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        dr4 dr4Var = new dr4();
        dr4Var.r = jk7.n("audio/wav");
        dr4Var.s = jk7.n(str);
        dr4Var.i = i7;
        dr4Var.j = i7;
        dr4Var.t = max;
        dr4Var.M = i2;
        int i8 = st9Var.e;
        dr4Var.N = i8 == 0 ? -1 : i8 << 2;
        dr4Var.O = i3;
        dr4Var.P = i;
        this.d = new er4(dr4Var);
    }

    @Override // u2d
    public final boolean a(cd3 cd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(cd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        st9 st9Var = this.c;
        int i3 = st9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = st9Var.b;
            String str = hic.a;
            long b0 = j3 + hic.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // u2d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // u2d
    public final void c(int i, long j) {
        y2d y2dVar = new y2d(this.c, 1, i, j);
        this.a.m0(y2dVar);
        er4 er4Var = this.d;
        v7c v7cVar = this.b;
        v7cVar.g(er4Var);
        v7cVar.d(y2dVar.e);
    }
}
