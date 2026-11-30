// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cw2 extends pg0 {
    public final int F;
    public final long G;
    public final p31 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public cw2(t73 t73Var, z73 z73Var, np4 np4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, p31 p31Var) {
        super(t73Var, z73Var, np4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = p31Var;
    }

    @Override // wc6
    public final void a() {
        uh2 uh2Var = this.y;
        uh2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (pw9 pw9Var : (pw9[]) uh2Var.c) {
                if (pw9Var.I != j) {
                    pw9Var.I = j;
                    pw9Var.C = true;
                }
            }
            p31 p31Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            p31Var.b(uh2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            z73 b = this.b.b(this.I);
            v5b v5bVar = this.r;
            ob3 ob3Var = new ob3(v5bVar, b.e, v5bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(ob3Var, p31.s);
                    u0f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = ob3Var.d - this.b.e;
                }
            }
            np4 np4Var = this.d;
            String str = np4Var.s;
            int i = np4Var.V;
            int i2 = np4Var.W;
            if (oi7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                v5c X = uh2Var.X(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    X.e(0, new i18());
                    X.a(i4 * j5, 0, 0, 0, null);
                }
            }
            tle.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            tle.a(this.r);
            throw th;
        }
    }

    @Override // mo6
    public final long b() {
        return this.s + this.F;
    }

    @Override // wc6
    public final void c() {
        this.J = true;
    }

    @Override // mo6
    public final boolean d() {
        return this.K;
    }
}
