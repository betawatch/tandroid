// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cm2 implements v9a {
    public final dm2 a;
    public final t9a b;
    public final int c;
    public boolean d;
    public final /* synthetic */ dm2 e;

    public cm2(dm2 dm2Var, dm2 dm2Var2, t9a t9aVar, int i) {
        this.e = dm2Var;
        this.a = dm2Var2;
        this.b = t9aVar;
        this.c = i;
    }

    @Override // v9a
    public final int a() {
        return 0;
    }

    public final void c() {
        if (this.d) {
            return;
        }
        dm2 dm2Var = this.e;
        jr jrVar = dm2Var.h;
        int[] iArr = dm2Var.b;
        int i = this.c;
        jrVar.j(iArr[i], dm2Var.c[i], 0, null, dm2Var.N);
        this.d = true;
    }

    @Override // v9a
    public final boolean j() {
        dm2 dm2Var = this.e;
        return !dm2Var.z() && this.b.A(dm2Var.V);
    }

    @Override // v9a
    public final int n(long j) {
        dm2 dm2Var = this.e;
        if (dm2Var.z()) {
            return 0;
        }
        boolean z = dm2Var.V;
        t9a t9aVar = this.b;
        int x = t9aVar.x(j, z);
        ij0 ij0Var = dm2Var.P;
        if (ij0Var != null) {
            x = Math.min(x, ij0Var.d(this.c + 1) - t9aVar.v());
        }
        t9aVar.L(x);
        if (x > 0) {
            c();
        }
        return x;
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        dm2 dm2Var = this.e;
        if (dm2Var.z()) {
            return -3;
        }
        ij0 ij0Var = dm2Var.P;
        t9a t9aVar = this.b;
        if (ij0Var != null && ij0Var.d(this.c + 1) <= t9aVar.v()) {
            return -3;
        }
        c();
        return t9aVar.F(si4Var, se3Var, i, dm2Var.V);
    }

    @Override // v9a
    public final void b() {
    }
}
