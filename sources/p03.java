// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p03 extends lj0 {
    public final int I;
    public final long J;
    public final o61 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public p03(mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, o61 o61Var) {
        super(mc3Var, sc3Var, ix4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = o61Var;
    }

    @Override // wn6
    public final void a() {
        ab7 ab7Var = this.y;
        ab7Var.getClass();
        if (this.L == 0) {
            long j = this.J;
            for (aba abaVar : (aba[]) ab7Var.c) {
                if (abaVar.I != j) {
                    abaVar.I = j;
                    abaVar.C = true;
                }
            }
            o61 o61Var = this.K;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.J;
            long j4 = this.x;
            o61Var.b(ab7Var, j3, j4 != -9223372036854775807L ? j4 - this.J : -9223372036854775807L);
        }
        try {
            sc3 b = this.b.b(this.L);
            qlb qlbVar = this.r;
            xg3 xg3Var = new xg3(qlbVar, b.e, qlbVar.open(b));
            while (!this.M) {
                try {
                    int b2 = this.K.a.b(xg3Var, o61.s);
                    alf.q(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.L = xg3Var.d - this.b.e;
                }
            }
            ix4 ix4Var = this.d;
            String str = ix4Var.s;
            int i = ix4Var.V;
            int i2 = ix4Var.W;
            if (zt7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                vmc R = ab7Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new ye8());
                    R.a(i4 * j5, 0, 0, 0, null);
                }
            }
            b6f.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            b6f.a(this.r);
            throw th;
        }
    }

    @Override // g07
    public final long b() {
        return this.s + this.I;
    }

    @Override // g07
    public final boolean c() {
        return this.N;
    }

    @Override // wn6
    public final void i() {
        this.M = true;
    }
}
