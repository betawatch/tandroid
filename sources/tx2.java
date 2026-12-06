// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tx2 extends sh0 {
    public final int F;
    public final long G;
    public final s41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public tx2(l93 l93Var, r93 r93Var, or4 or4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, s41 s41Var) {
        super(l93Var, r93Var, or4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = s41Var;
    }

    @Override // ef6
    public final void a() {
        fj2 fj2Var = this.y;
        fj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (a0a a0aVar : (a0a[]) fj2Var.c) {
                if (a0aVar.I != j) {
                    a0aVar.I = j;
                    a0aVar.C = true;
                }
            }
            s41 s41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            s41Var.b(fj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            r93 b = this.b.b(this.I);
            q9b q9bVar = this.r;
            hd3 hd3Var = new hd3(q9bVar, b.e, q9bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(hd3Var, s41.s);
                    u4f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = hd3Var.d - this.b.e;
                }
            }
            or4 or4Var = this.d;
            String str = or4Var.s;
            int i = or4Var.V;
            int i2 = or4Var.W;
            if (al7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                p9c P = fj2Var.P(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    P.e(0, new r48());
                    P.a(i4 * j5, 0, 0, 0, null);
                }
            }
            wpe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            wpe.a(this.r);
            throw th;
        }
    }

    @Override // wq6
    public final long b() {
        return this.s + this.F;
    }

    @Override // ef6
    public final void c() {
        this.J = true;
    }

    @Override // wq6
    public final boolean d() {
        return this.K;
    }
}
