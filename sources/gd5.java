// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gd5 implements ta4 {
    public final ua4 a;
    public final ua4 b;
    public final dn0 c;
    public final dn0 d;
    public final nsc e;
    public final sc5 f;
    public boolean h;

    public gd5(nsc nscVar, sc5 sc5Var) {
        k63 k63Var = k63.h;
        this.a = new ua4(1, this, k63Var, 350L);
        this.b = new ua4(2, this, k63Var, 350L);
        this.c = new dn0(0, this, k63Var, 350L, true);
        this.d = new dn0(3, this, k63Var, 350L, true);
        this.h = true;
        this.e = nscVar;
        this.f = sc5Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        nsc nscVar = this.e;
        if (i == 1) {
            nscVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            nscVar.setTranslationY(this.b.f);
        }
        dn0 dn0Var = this.d;
        dn0 dn0Var2 = this.c;
        if (i == 0) {
            nscVar.setAlpha(pl.T1(0.5f, 1.0f, dn0Var.e) * dn0Var2.e);
            nscVar.setScaleX(pl.T1(0.3f, 1.0f, f));
            nscVar.setScaleY(pl.T1(0.3f, 1.0f, f));
            nscVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            nscVar.setAlpha(pl.T1(0.5f, 1.0f, dn0Var.e) * dn0Var2.e);
        }
        sc5 sc5Var = this.f;
        if (sc5Var != null) {
            sc5Var.run();
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
