// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ey2 extends zh0 {
    public final int F;
    public final long G;
    public final u41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public ey2(x93 x93Var, da3 da3Var, is4 is4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, u41 u41Var) {
        super(x93Var, da3Var, is4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = u41Var;
    }

    @Override // vh6
    public final void a() {
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (r3a r3aVar : (r3a[]) vj2Var.c) {
                if (r3aVar.I != j) {
                    r3aVar.I = j;
                    r3aVar.C = true;
                }
            }
            u41 u41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            u41Var.b(vj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            da3 b = this.b.b(this.I);
            udb udbVar = this.r;
            sd3 sd3Var = new sd3(udbVar, b.e, udbVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(sd3Var, u41.s);
                    uaf.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = sd3Var.d - this.b.e;
                }
            }
            is4 is4Var = this.d;
            String str = is4Var.s;
            int i = is4Var.V;
            int i2 = is4Var.W;
            if (yn7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                wec c0 = vj2Var.c0(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    c0.e(0, new m88());
                    c0.a(i4 * j5, 0, 0, 0, null);
                }
            }
            pve.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            pve.a(this.r);
            throw th;
        }
    }

    @Override // cu6
    public final long b() {
        return this.s + this.F;
    }

    @Override // vh6
    public final void c() {
        this.J = true;
    }

    @Override // cu6
    public final boolean d() {
        return this.K;
    }
}
