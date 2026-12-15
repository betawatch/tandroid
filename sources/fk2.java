// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fk2 implements u1a {
    public final gk2 a;
    public final s1a b;
    public final int c;
    public boolean d;
    public final /* synthetic */ gk2 e;

    public fk2(gk2 gk2Var, gk2 gk2Var2, s1a s1aVar, int i) {
        this.e = gk2Var;
        this.a = gk2Var2;
        this.b = s1aVar;
        this.c = i;
    }

    @Override // u1a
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

    @Override // u1a
    public final boolean j() {
        gk2 gk2Var = this.e;
        return !gk2Var.B() && this.b.A(gk2Var.S);
    }

    @Override // u1a
    public final int o(long j) {
        gk2 gk2Var = this.e;
        if (gk2Var.B()) {
            return 0;
        }
        boolean z = gk2Var.S;
        s1a s1aVar = this.b;
        int x = s1aVar.x(j, z);
        zh0 zh0Var = gk2Var.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(this.c + 1) - s1aVar.v());
        }
        s1aVar.L(x);
        if (x > 0) {
            c();
        }
        return x;
    }

    @Override // u1a
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
        gk2 gk2Var = this.e;
        if (gk2Var.B()) {
            return -3;
        }
        zh0 zh0Var = gk2Var.M;
        s1a s1aVar = this.b;
        if (zh0Var != null && zh0Var.e(this.c + 1) <= s1aVar.v()) {
            return -3;
        }
        c();
        return s1aVar.F(oq4Var, nc3Var, i, gk2Var.S);
    }

    @Override // u1a
    public final void b() {
    }
}
