// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h03 extends ij0 {
    public final int I;
    public final long J;
    public final i61 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public h03(ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, i61 i61Var) {
        super(ec3Var, kc3Var, cx4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = i61Var;
    }

    @Override // pn6
    public final void a() {
        sa7 sa7Var = this.y;
        sa7Var.getClass();
        if (this.L == 0) {
            long j = this.J;
            for (saa saaVar : (saa[]) sa7Var.c) {
                if (saaVar.I != j) {
                    saaVar.I = j;
                    saaVar.C = true;
                }
            }
            i61 i61Var = this.K;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.J;
            long j4 = this.x;
            i61Var.b(sa7Var, j3, j4 != -9223372036854775807L ? j4 - this.J : -9223372036854775807L);
        }
        try {
            kc3 b = this.b.b(this.L);
            jlb jlbVar = this.r;
            pg3 pg3Var = new pg3(jlbVar, b.e, jlbVar.open(b));
            while (!this.M) {
                try {
                    int b2 = this.K.a.b(pg3Var, i61.s);
                    i4h.q(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.L = pg3Var.d - this.b.e;
                }
            }
            cx4 cx4Var = this.d;
            String str = cx4Var.s;
            int i = cx4Var.V;
            int i2 = cx4Var.W;
            if (vt7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                z5e K = sa7Var.K(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    K.e(0, new te8());
                    K.a(i4 * j5, 0, 0, 0, null);
                }
            }
            lpg.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            lpg.a(this.r);
            throw th;
        }
    }

    @Override // yz6
    public final long b() {
        return this.s + this.I;
    }

    @Override // yz6
    public final boolean c() {
        return this.N;
    }

    @Override // pn6
    public final void p() {
        this.M = true;
    }
}
