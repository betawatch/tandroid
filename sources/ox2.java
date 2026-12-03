// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ox2 extends nh0 {
    public final int F;
    public final long G;
    public final m41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public ox2(g93 g93Var, m93 m93Var, cr4 cr4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, m41 m41Var) {
        super(g93Var, m93Var, cr4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = m41Var;
    }

    @Override // ne6
    public final void a() {
        aj2 aj2Var = this.y;
        aj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (hy9 hy9Var : (hy9[]) aj2Var.c) {
                if (hy9Var.I != j) {
                    hy9Var.I = j;
                    hy9Var.C = true;
                }
            }
            m41 m41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            m41Var.b(aj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            m93 b = this.b.b(this.I);
            t7b t7bVar = this.r;
            bd3 bd3Var = new bd3(t7bVar, b.e, t7bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(bd3Var, m41.s);
                    v2f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = bd3Var.d - this.b.e;
                }
            }
            cr4 cr4Var = this.d;
            String str = cr4Var.s;
            int i = cr4Var.V;
            int i2 = cr4Var.W;
            if (ik7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                u7c R = aj2Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new c38());
                    R.a(i4 * j5, 0, 0, 0, null);
                }
            }
            boe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            boe.a(this.r);
            throw th;
        }
    }

    @Override // dq6
    public final long b() {
        return this.s + this.F;
    }

    @Override // dq6
    public final boolean c() {
        return this.K;
    }

    @Override // ne6
    public final void e() {
        this.J = true;
    }
}
