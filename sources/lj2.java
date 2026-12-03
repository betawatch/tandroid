// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lj2 implements ky9 {
    public final mj2 a;
    public final iy9 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ mj2 e;

    public lj2(mj2 mj2Var, mj2 mj2Var2, iy9 iy9Var, int i) {
        this.e = mj2Var;
        this.a = mj2Var2;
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
        mj2 mj2Var = this.e;
        xp xpVar = mj2Var.h;
        int[] iArr = mj2Var.b;
        int i = this.c;
        xpVar.i(iArr[i], mj2Var.c[i], 0, null, mj2Var.K);
        this.d = true;
    }

    @Override // ky9
    public final boolean i() {
        mj2 mj2Var = this.e;
        return !mj2Var.y() && this.b.A(mj2Var.S);
    }

    @Override // ky9
    public final int m(long j) {
        mj2 mj2Var = this.e;
        if (mj2Var.y()) {
            return 0;
        }
        boolean z = mj2Var.S;
        iy9 iy9Var = this.b;
        int x = iy9Var.x(j, z);
        oh0 oh0Var = mj2Var.M;
        if (oh0Var != null) {
            x = Math.min(x, oh0Var.d(this.c + 1) - iy9Var.v());
        }
        iy9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // ky9
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        mj2 mj2Var = this.e;
        if (mj2Var.y()) {
            return -3;
        }
        oh0 oh0Var = mj2Var.M;
        iy9 iy9Var = this.b;
        if (oh0Var != null && oh0Var.d(this.c + 1) <= iy9Var.v()) {
            return -3;
        }
        b();
        return iy9Var.F(em4Var, sb3Var, i, mj2Var.S);
    }

    @Override // ky9
    public final void g() {
    }
}
