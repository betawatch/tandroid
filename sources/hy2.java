// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hy2 extends zh0 {
    public final int F;
    public final long G;
    public final x41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public hy2(ca3 ca3Var, ia3 ia3Var, is4 is4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, x41 x41Var) {
        super(ca3Var, ia3Var, is4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = x41Var;
    }

    @Override // jh6
    public final void a() {
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (y1a y1aVar : (y1a[]) vj2Var.c) {
                if (y1aVar.I != j) {
                    y1aVar.I = j;
                    y1aVar.C = true;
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
            acb acbVar = this.r;
            yd3 yd3Var = new yd3(acbVar, b.e, acbVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(yd3Var, x41.s);
                    o7f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = yd3Var.d - this.b.e;
                }
            }
            is4 is4Var = this.d;
            String str = is4Var.s;
            int i = is4Var.V;
            int i2 = is4Var.W;
            if (wm7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                hcc P = vj2Var.P(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    P.e(0, new v68());
                    P.a(i4 * j5, 0, 0, 0, null);
                }
            }
            use.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            use.a(this.r);
            throw th;
        }
    }

    @Override // at6
    public final long b() {
        return this.s + this.F;
    }

    @Override // jh6
    public final void c() {
        this.J = true;
    }

    @Override // at6
    public final boolean d() {
        return this.K;
    }
}
