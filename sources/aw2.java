// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class aw2 extends ji0 {
    public final int I;
    public final long J;
    public final u41 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public aw2(t73 t73Var, z73 z73Var, qq4 qq4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, u41 u41Var) {
        super(t73Var, z73Var, qq4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = u41Var;
    }

    @Override // zd6
    public final void a() {
        e17 e17Var = this.y;
        e17Var.getClass();
        if (this.L == 0) {
            long j = this.J;
            for (yw9 yw9Var : (yw9[]) e17Var.c) {
                if (yw9Var.I != j) {
                    yw9Var.I = j;
                    yw9Var.C = true;
                }
            }
            u41 u41Var = this.K;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.J;
            long j4 = this.x;
            u41Var.b(e17Var, j3, j4 != -9223372036854775807L ? j4 - this.J : -9223372036854775807L);
        }
        try {
            z73 b = this.b.b(this.L);
            w4b w4bVar = this.r;
            ec3 ec3Var = new ec3(w4bVar, b.e, w4bVar.open(b));
            while (!this.M) {
                try {
                    int b2 = this.K.a.b(ec3Var, u41.s);
                    a7i.q(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.L = ec3Var.d - this.b.e;
                }
            }
            qq4 qq4Var = this.d;
            String str = qq4Var.s;
            int i = qq4Var.V;
            int i2 = qq4Var.W;
            if (rj7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                m8f F = e17Var.F(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    F.e(0, new h48());
                    F.a(i4 * j5, 0, 0, 0, null);
                }
            }
            fsh.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            fsh.a(this.r);
            throw th;
        }
    }

    @Override // zd6
    public final void b() {
        this.M = true;
    }

    @Override // kq6
    public final long c() {
        return this.s + this.I;
    }

    @Override // kq6
    public final boolean d() {
        return this.N;
    }
}
