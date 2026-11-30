// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aw2 extends pg0 {
    public final int F;
    public final long G;
    public final p31 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public aw2(q73 q73Var, w73 w73Var, ip4 ip4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, p31 p31Var) {
        super(q73Var, w73Var, ip4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = p31Var;
    }

    @Override // sb6
    public final void a() {
        th2 th2Var = this.y;
        th2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (hv9 hv9Var : (hv9[]) th2Var.c) {
                if (hv9Var.I != j) {
                    hv9Var.I = j;
                    hv9Var.C = true;
                }
            }
            p31 p31Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            p31Var.b(th2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            w73 b = this.b.b(this.I);
            p4b p4bVar = this.r;
            lb3 lb3Var = new lb3(p4bVar, b.e, p4bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(lb3Var, p31.s);
                    yye.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = lb3Var.d - this.b.e;
                }
            }
            ip4 ip4Var = this.d;
            String str = ip4Var.s;
            int i = ip4Var.V;
            int i2 = ip4Var.W;
            if (lh7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                o4c V = th2Var.V(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    V.e(0, new b08());
                    V.a(i4 * j5, 0, 0, 0, null);
                }
            }
            ije.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            ije.a(this.r);
            throw th;
        }
    }

    @Override // kn6
    public final long b() {
        return this.s + this.F;
    }

    @Override // sb6
    public final void c() {
        this.J = true;
    }

    @Override // kn6
    public final boolean d() {
        return this.K;
    }
}
