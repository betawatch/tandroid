// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jm2 implements caa {
    public final km2 a;
    public final aaa b;
    public final int c;
    public boolean d;
    public final /* synthetic */ km2 e;

    public jm2(km2 km2Var, km2 km2Var2, aaa aaaVar, int i) {
        this.e = km2Var;
        this.a = km2Var2;
        this.b = aaaVar;
        this.c = i;
    }

    @Override // caa
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        km2 km2Var = this.e;
        lr lrVar = km2Var.h;
        int[] iArr = km2Var.b;
        int i = this.c;
        lrVar.j(iArr[i], km2Var.c[i], 0, null, km2Var.N);
        this.d = true;
    }

    @Override // caa
    public final boolean j() {
        km2 km2Var = this.e;
        return !km2Var.A() && this.b.A(km2Var.V);
    }

    @Override // caa
    public final int o(long j) {
        km2 km2Var = this.e;
        if (km2Var.A()) {
            return 0;
        }
        boolean z = km2Var.V;
        aaa aaaVar = this.b;
        int x = aaaVar.x(j, z);
        lj0 lj0Var = km2Var.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(this.c + 1) - aaaVar.v());
        }
        aaaVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // caa
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        km2 km2Var = this.e;
        if (km2Var.A()) {
            return -3;
        }
        lj0 lj0Var = km2Var.P;
        aaa aaaVar = this.b;
        if (lj0Var != null && lj0Var.d(this.c + 1) <= aaaVar.v()) {
            return -3;
        }
        b();
        return aaaVar.F(yi4Var, ze3Var, i, km2Var.V);
    }

    @Override // caa
    public final void g() {
    }
}
