// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ox2 extends nh0 {
    public final int F;
    public final long G;
    public final m41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public ox2(g93 g93Var, m93 m93Var, dr4 dr4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, m41 m41Var) {
        super(g93Var, m93Var, dr4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = m41Var;
    }

    @Override // oe6
    public final void a() {
        aj2 aj2Var = this.y;
        aj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (iy9 iy9Var : (iy9[]) aj2Var.c) {
                if (iy9Var.I != j) {
                    iy9Var.I = j;
                    iy9Var.C = true;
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
            u7b u7bVar = this.r;
            bd3 bd3Var = new bd3(u7bVar, b.e, u7bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(bd3Var, m41.s);
                    w2f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = bd3Var.d - this.b.e;
                }
            }
            dr4 dr4Var = this.d;
            String str = dr4Var.s;
            int i = dr4Var.V;
            int i2 = dr4Var.W;
            if (jk7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                v7c R = aj2Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new d38());
                    R.a(i4 * j5, 0, 0, 0, null);
                }
            }
            coe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            coe.a(this.r);
            throw th;
        }
    }

    @Override // eq6
    public final long b() {
        return this.s + this.F;
    }

    @Override // eq6
    public final boolean c() {
        return this.K;
    }

    @Override // oe6
    public final void e() {
        this.J = true;
    }
}
