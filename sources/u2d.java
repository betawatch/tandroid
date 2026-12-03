// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class u2d implements t2d {
    public final ga4 a;
    public final u7c b;
    public final rt9 c;
    public final cr4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public u2d(ga4 ga4Var, u7c u7cVar, rt9 rt9Var, String str, int i) {
        this.a = ga4Var;
        this.b = u7cVar;
        this.c = rt9Var;
        int i2 = rt9Var.a;
        int i3 = rt9Var.b;
        int i4 = (rt9Var.d * i2) / 8;
        int i5 = rt9Var.c;
        if (i5 != i4) {
            throw f38.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        br4 br4Var = new br4();
        br4Var.r = ik7.n("audio/wav");
        br4Var.s = ik7.n(str);
        br4Var.i = i7;
        br4Var.j = i7;
        br4Var.t = max;
        br4Var.M = i2;
        int i8 = rt9Var.e;
        br4Var.N = i8 == 0 ? -1 : i8 << 2;
        br4Var.O = i3;
        br4Var.P = i;
        this.d = new cr4(br4Var);
    }

    @Override // t2d
    public final boolean a(bd3 bd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(bd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        rt9 rt9Var = this.c;
        int i3 = rt9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = rt9Var.b;
            String str = gic.a;
            long b0 = j3 + gic.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // t2d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // t2d
    public final void c(int i, long j) {
        x2d x2dVar = new x2d(this.c, 1, i, j);
        this.a.m0(x2dVar);
        cr4 cr4Var = this.d;
        u7c u7cVar = this.b;
        u7cVar.g(cr4Var);
        u7cVar.d(x2dVar.e);
    }
}
