// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ox2 extends oh0 {
    public final int F;
    public final long G;
    public final n41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public ox2(g93 g93Var, m93 m93Var, mr4 mr4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, n41 n41Var) {
        super(g93Var, m93Var, mr4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = n41Var;
    }

    @Override // ze6
    public final void a() {
        aj2 aj2Var = this.y;
        aj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (pz9 pz9Var : (pz9[]) aj2Var.c) {
                if (pz9Var.I != j) {
                    pz9Var.I = j;
                    pz9Var.C = true;
                }
            }
            n41 n41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            n41Var.b(aj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            m93 b = this.b.b(this.I);
            h9b h9bVar = this.r;
            bd3 bd3Var = new bd3(h9bVar, b.e, h9bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(bd3Var, n41.s);
                    q4f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = bd3Var.d - this.b.e;
                }
            }
            mr4 mr4Var = this.d;
            String str = mr4Var.s;
            int i = mr4Var.V;
            int i2 = mr4Var.W;
            if (uk7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                j9c R = aj2Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new l48());
                    R.a(i4 * j5, 0, 0, 0, null);
                }
            }
            rpe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            rpe.a(this.r);
            throw th;
        }
    }

    @Override // qq6
    public final long b() {
        return this.s + this.F;
    }

    @Override // qq6
    public final boolean c() {
        return this.K;
    }

    @Override // ze6
    public final void e() {
        this.J = true;
    }
}
