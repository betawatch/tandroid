// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class px2 extends oh0 {
    public final int F;
    public final long G;
    public final n41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public px2(h93 h93Var, n93 n93Var, er4 er4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, n41 n41Var) {
        super(h93Var, n93Var, er4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = n41Var;
    }

    @Override // pe6
    public final void a() {
        bj2 bj2Var = this.y;
        bj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (iy9 iy9Var : (iy9[]) bj2Var.c) {
                if (iy9Var.I != j) {
                    iy9Var.I = j;
                    iy9Var.C = true;
                }
            }
            n41 n41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            n41Var.b(bj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            n93 b = this.b.b(this.I);
            u7b u7bVar = this.r;
            cd3 cd3Var = new cd3(u7bVar, b.e, u7bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(cd3Var, n41.s);
                    v2f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = cd3Var.d - this.b.e;
                }
            }
            er4 er4Var = this.d;
            String str = er4Var.s;
            int i = er4Var.V;
            int i2 = er4Var.W;
            if (jk7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                v7c R = bj2Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new d38());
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

    @Override // fq6
    public final long b() {
        return this.s + this.F;
    }

    @Override // fq6
    public final boolean c() {
        return this.K;
    }

    @Override // pe6
    public final void e() {
        this.J = true;
    }
}
