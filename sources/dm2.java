// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dm2 implements uaa {
    public final em2 a;
    public final saa b;
    public final int c;
    public boolean d;
    public final /* synthetic */ em2 e;

    public dm2(em2 em2Var, em2 em2Var2, saa saaVar, int i) {
        this.e = em2Var;
        this.a = em2Var2;
        this.b = saaVar;
        this.c = i;
    }

    @Override // uaa
    public final int a() {
        return 0;
    }

    public final void c() {
        if (this.d) {
            return;
        }
        em2 em2Var = this.e;
        jr jrVar = em2Var.h;
        int[] iArr = em2Var.b;
        int i = this.c;
        jrVar.j(iArr[i], em2Var.c[i], 0, null, em2Var.N);
        this.d = true;
    }

    @Override // uaa
    public final boolean j() {
        em2 em2Var = this.e;
        return !em2Var.z() && this.b.A(em2Var.V);
    }

    @Override // uaa
    public final int n(long j) {
        em2 em2Var = this.e;
        if (em2Var.z()) {
            return 0;
        }
        boolean z = em2Var.V;
        saa saaVar = this.b;
        int x = saaVar.x(j, z);
        ij0 ij0Var = em2Var.P;
        if (ij0Var != null) {
            x = Math.min(x, ij0Var.d(this.c + 1) - saaVar.v());
        }
        saaVar.L(x);
        if (x > 0) {
            c();
        }
        return x;
    }

    @Override // uaa
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        em2 em2Var = this.e;
        if (em2Var.z()) {
            return -3;
        }
        ij0 ij0Var = em2Var.P;
        saa saaVar = this.b;
        if (ij0Var != null && ij0Var.d(this.c + 1) <= saaVar.v()) {
            return -3;
        }
        c();
        return saaVar.F(ti4Var, te3Var, i, em2Var.V);
    }

    @Override // uaa
    public final void b() {
    }
}
