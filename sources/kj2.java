// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kj2 implements ky9 {
    public final lj2 a;
    public final iy9 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ lj2 e;

    public kj2(lj2 lj2Var, lj2 lj2Var2, iy9 iy9Var, int i) {
        this.e = lj2Var;
        this.a = lj2Var2;
        this.b = iy9Var;
        this.c = i;
    }

    @Override // ky9
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        lj2 lj2Var = this.e;
        wp wpVar = lj2Var.h;
        int[] iArr = lj2Var.b;
        int i = this.c;
        wpVar.i(iArr[i], lj2Var.c[i], 0, null, lj2Var.K);
        this.d = true;
    }

    @Override // ky9
    public final boolean i() {
        lj2 lj2Var = this.e;
        return !lj2Var.y() && this.b.A(lj2Var.S);
    }

    @Override // ky9
    public final int m(long j) {
        lj2 lj2Var = this.e;
        if (lj2Var.y()) {
            return 0;
        }
        boolean z = lj2Var.S;
        iy9 iy9Var = this.b;
        int x = iy9Var.x(j, z);
        nh0 nh0Var = lj2Var.M;
        if (nh0Var != null) {
            x = Math.min(x, nh0Var.d(this.c + 1) - iy9Var.v());
        }
        iy9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // ky9
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        lj2 lj2Var = this.e;
        if (lj2Var.y()) {
            return -3;
        }
        nh0 nh0Var = lj2Var.M;
        iy9 iy9Var = this.b;
        if (nh0Var != null && nh0Var.d(this.c + 1) <= iy9Var.v()) {
            return -3;
        }
        b();
        return iy9Var.F(em4Var, rb3Var, i, lj2Var.S);
    }

    @Override // ky9
    public final void g() {
    }
}
