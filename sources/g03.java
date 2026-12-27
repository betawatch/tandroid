// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g03 extends ij0 {
    public final int I;
    public final long J;
    public final h61 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public g03(dc3 dc3Var, jc3 jc3Var, bx4 bx4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, h61 h61Var) {
        super(dc3Var, jc3Var, bx4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = h61Var;
    }

    @Override // nn6
    public final void a() {
        ea7 ea7Var = this.y;
        ea7Var.getClass();
        if (this.L == 0) {
            long j = this.J;
            for (t9a t9aVar : (t9a[]) ea7Var.c) {
                if (t9aVar.I != j) {
                    t9aVar.I = j;
                    t9aVar.C = true;
                }
            }
            h61 h61Var = this.K;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.J;
            long j4 = this.x;
            h61Var.b(ea7Var, j3, j4 != -9223372036854775807L ? j4 - this.J : -9223372036854775807L);
        }
        try {
            jc3 b = this.b.b(this.L);
            kkb kkbVar = this.r;
            og3 og3Var = new og3(kkbVar, b.e, kkbVar.open(b));
            while (!this.M) {
                try {
                    int b2 = this.K.a.b(og3Var, h61.s);
                    v2h.q(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.L = og3Var.d - this.b.e;
                }
            }
            bx4 bx4Var = this.d;
            String str = bx4Var.s;
            int i = bx4Var.V;
            int i2 = bx4Var.W;
            if (ht7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                m4e K = ea7Var.K(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    K.e(0, new td8());
                    K.a(i4 * j5, 0, 0, 0, null);
                }
            }
            xng.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            xng.a(this.r);
            throw th;
        }
    }

    @Override // kz6
    public final long b() {
        return this.s + this.I;
    }

    @Override // kz6
    public final boolean c() {
        return this.N;
    }

    @Override // nn6
    public final void p() {
        this.M = true;
    }
}
