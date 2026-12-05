// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kj2 implements rz9 {
    public final lj2 a;
    public final pz9 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ lj2 e;

    public kj2(lj2 lj2Var, lj2 lj2Var2, pz9 pz9Var, int i) {
        this.e = lj2Var;
        this.a = lj2Var2;
        this.b = pz9Var;
        this.c = i;
    }

    @Override // rz9
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        lj2 lj2Var = this.e;
        xp xpVar = lj2Var.h;
        int[] iArr = lj2Var.b;
        int i = this.c;
        xpVar.i(iArr[i], lj2Var.c[i], 0, null, lj2Var.K);
        this.d = true;
    }

    @Override // rz9
    public final boolean i() {
        lj2 lj2Var = this.e;
        return !lj2Var.y() && this.b.A(lj2Var.S);
    }

    @Override // rz9
    public final int m(long j) {
        lj2 lj2Var = this.e;
        if (lj2Var.y()) {
            return 0;
        }
        boolean z = lj2Var.S;
        pz9 pz9Var = this.b;
        int x = pz9Var.x(j, z);
        oh0 oh0Var = lj2Var.M;
        if (oh0Var != null) {
            x = Math.min(x, oh0Var.d(this.c + 1) - pz9Var.v());
        }
        pz9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // rz9
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        lj2 lj2Var = this.e;
        if (lj2Var.y()) {
            return -3;
        }
        oh0 oh0Var = lj2Var.M;
        pz9 pz9Var = this.b;
        if (oh0Var != null && oh0Var.d(this.c + 1) <= pz9Var.v()) {
            return -3;
        }
        b();
        return pz9Var.F(nm4Var, rb3Var, i, lj2Var.S);
    }

    @Override // rz9
    public final void g() {
    }
}
