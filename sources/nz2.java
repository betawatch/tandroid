// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nz2 extends li0 {
    public final int I;
    public final long J;
    public final o51 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public nz2(ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, o51 o51Var) {
        super(ib3Var, ob3Var, ew4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = o51Var;
    }

    @Override // nm6
    public final void a() {
        yk2 yk2Var = this.y;
        yk2Var.getClass();
        if (this.L == 0) {
            long j = this.J;
            for (m9a m9aVar : (m9a[]) yk2Var.c) {
                if (m9aVar.I != j) {
                    m9aVar.I = j;
                    m9aVar.C = true;
                }
            }
            o51 o51Var = this.K;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.J;
            long j4 = this.x;
            o51Var.b(yk2Var, j3, j4 != -9223372036854775807L ? j4 - this.J : -9223372036854775807L);
        }
        try {
            ob3 b = this.b.b(this.L);
            sjb sjbVar = this.r;
            tf3 tf3Var = new tf3(sjbVar, b.e, sjbVar.open(b));
            while (!this.M) {
                try {
                    int b2 = this.K.a.b(tf3Var, o51.s);
                    nif.q(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.L = tf3Var.d - this.b.e;
                }
            }
            ew4 ew4Var = this.d;
            String str = ew4Var.s;
            int i = ew4Var.V;
            int i2 = ew4Var.W;
            if (ns7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                rkc d0 = yk2Var.d0(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    d0.e(0, new jd8());
                    d0.a(i4 * j5, 0, 0, 0, null);
                }
            }
            o3f.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            o3f.a(this.r);
            throw th;
        }
    }

    @Override // vy6
    public final long b() {
        return this.s + this.I;
    }

    @Override // vy6
    public final boolean c() {
        return this.N;
    }

    @Override // nm6
    public final void g() {
        this.M = true;
    }
}
