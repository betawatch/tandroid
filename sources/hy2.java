// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hy2 extends zh0 {
    public final int F;
    public final long G;
    public final x41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public hy2(ca3 ca3Var, ia3 ia3Var, fs4 fs4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, x41 x41Var) {
        super(ca3Var, ia3Var, fs4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = x41Var;
    }

    @Override // eh6
    public final void a() {
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (s1a s1aVar : (s1a[]) vj2Var.c) {
                if (s1aVar.I != j) {
                    s1aVar.I = j;
                    s1aVar.C = true;
                }
            }
            x41 x41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            x41Var.b(vj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            ia3 b = this.b.b(this.I);
            ubb ubbVar = this.r;
            yd3 yd3Var = new yd3(ubbVar, b.e, ubbVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(yd3Var, x41.s);
                    a7f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = yd3Var.d - this.b.e;
                }
            }
            fs4 fs4Var = this.d;
            String str = fs4Var.s;
            int i = fs4Var.V;
            int i2 = fs4Var.W;
            if (qm7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                wbc P = vj2Var.P(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    P.e(0, new p68());
                    P.a(i4 * j5, 0, 0, 0, null);
                }
            }
            gse.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            gse.a(this.r);
            throw th;
        }
    }

    @Override // vs6
    public final long b() {
        return this.s + this.F;
    }

    @Override // eh6
    public final void c() {
        this.J = true;
    }

    @Override // vs6
    public final boolean d() {
        return this.K;
    }
}
