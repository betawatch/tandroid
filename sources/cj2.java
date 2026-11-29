// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cj2 implements tv9 {
    public final dj2 a;
    public final rv9 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ dj2 e;

    public cj2(dj2 dj2Var, dj2 dj2Var2, rv9 rv9Var, int i) {
        this.e = dj2Var;
        this.a = dj2Var2;
        this.b = rv9Var;
        this.c = i;
    }

    @Override // tv9
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        dj2 dj2Var = this.e;
        kq kqVar = dj2Var.h;
        int[] iArr = dj2Var.b;
        int i = this.c;
        kqVar.i(iArr[i], dj2Var.c[i], 0, null, dj2Var.K);
        this.d = true;
    }

    @Override // tv9
    public final boolean i() {
        dj2 dj2Var = this.e;
        return !dj2Var.y() && this.b.A(dj2Var.S);
    }

    @Override // tv9
    public final int m(long j) {
        dj2 dj2Var = this.e;
        if (dj2Var.y()) {
            return 0;
        }
        boolean z = dj2Var.S;
        rv9 rv9Var = this.b;
        int x = rv9Var.x(j, z);
        qh0 qh0Var = dj2Var.M;
        if (qh0Var != null) {
            x = Math.min(x, qh0Var.e(this.c + 1) - rv9Var.v());
        }
        rv9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // tv9
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        dj2 dj2Var = this.e;
        if (dj2Var.y()) {
            return -3;
        }
        qh0 qh0Var = dj2Var.M;
        rv9 rv9Var = this.b;
        if (qh0Var != null && qh0Var.e(this.c + 1) <= rv9Var.v()) {
            return -3;
        }
        b();
        return rv9Var.F(pk4Var, ab3Var, i, dj2Var.S);
    }

    @Override // tv9
    public final void g() {
    }
}
