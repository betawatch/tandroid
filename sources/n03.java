// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n03 extends lj0 {
    public final int I;
    public final long J;
    public final m61 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public n03(kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, m61 m61Var) {
        super(kc3Var, qc3Var, gx4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = m61Var;
    }

    @Override // tn6
    public final void a() {
        la7 la7Var = this.y;
        la7Var.getClass();
        if (this.L == 0) {
            long j = this.J;
            for (aaa aaaVar : (aaa[]) la7Var.c) {
                if (aaaVar.I != j) {
                    aaaVar.I = j;
                    aaaVar.C = true;
                }
            }
            m61 m61Var = this.K;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.J;
            long j4 = this.x;
            m61Var.b(la7Var, j3, j4 != -9223372036854775807L ? j4 - this.J : -9223372036854775807L);
        }
        try {
            qc3 b = this.b.b(this.L);
            rkb rkbVar = this.r;
            vg3 vg3Var = new vg3(rkbVar, b.e, rkbVar.open(b));
            while (!this.M) {
                try {
                    int b2 = this.K.a.b(vg3Var, m61.s);
                    tjf.q(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.L = vg3Var.d - this.b.e;
                }
            }
            gx4 gx4Var = this.d;
            String str = gx4Var.s;
            int i = gx4Var.V;
            int i2 = gx4Var.W;
            if (lt7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                llc R = la7Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new yd8());
                    R.a(i4 * j5, 0, 0, 0, null);
                }
            }
            w4f.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            w4f.a(this.r);
            throw th;
        }
    }

    @Override // rz6
    public final long b() {
        return this.s + this.I;
    }

    @Override // rz6
    public final boolean c() {
        return this.N;
    }

    @Override // tn6
    public final void i() {
        this.M = true;
    }
}
