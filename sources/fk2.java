// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fk2 implements a2a {
    public final gk2 a;
    public final y1a b;
    public final int c;
    public boolean d;
    public final /* synthetic */ gk2 e;

    public fk2(gk2 gk2Var, gk2 gk2Var2, y1a y1aVar, int i) {
        this.e = gk2Var;
        this.a = gk2Var2;
        this.b = y1aVar;
        this.c = i;
    }

    @Override // a2a
    public final int a() {
        return 0;
    }

    public final void c() {
        if (this.d) {
            return;
        }
        gk2 gk2Var = this.e;
        kq kqVar = gk2Var.h;
        int[] iArr = gk2Var.b;
        int i = this.c;
        kqVar.i(iArr[i], gk2Var.c[i], 0, null, gk2Var.K);
        this.d = true;
    }

    @Override // a2a
    public final boolean j() {
        gk2 gk2Var = this.e;
        return !gk2Var.B() && this.b.A(gk2Var.S);
    }

    @Override // a2a
    public final int o(long j) {
        gk2 gk2Var = this.e;
        if (gk2Var.B()) {
            return 0;
        }
        boolean z = gk2Var.S;
        y1a y1aVar = this.b;
        int x = y1aVar.x(j, z);
        zh0 zh0Var = gk2Var.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(this.c + 1) - y1aVar.v());
        }
        y1aVar.L(x);
        if (x > 0) {
            c();
        }
        return x;
    }

    @Override // a2a
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        gk2 gk2Var = this.e;
        if (gk2Var.B()) {
            return -3;
        }
        zh0 zh0Var = gk2Var.M;
        y1a y1aVar = this.b;
        if (zh0Var != null && zh0Var.e(this.c + 1) <= y1aVar.v()) {
            return -3;
        }
        c();
        return y1aVar.F(rq4Var, nc3Var, i, gk2Var.S);
    }

    @Override // a2a
    public final void b() {
    }
}
