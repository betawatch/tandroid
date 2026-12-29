// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pg5 implements lc4 {
    public final mc4 a;
    public final mc4 b;
    public final fo0 c;
    public final fo0 d;
    public final hnf e;
    public final s45 f;
    public boolean h;

    public pg5(hnf hnfVar, s45 s45Var) {
        i63 i63Var = i63.h;
        this.a = new mc4(1, this, i63Var, 350L);
        this.b = new mc4(2, this, i63Var, 350L);
        this.c = new fo0(0, this, i63Var, 350L, true);
        this.d = new fo0(3, this, i63Var, 350L, true);
        this.h = true;
        this.e = hnfVar;
        this.f = s45Var;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        hnf hnfVar = this.e;
        if (i == 1) {
            hnfVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            hnfVar.setTranslationY(this.b.f);
        }
        fo0 fo0Var = this.d;
        fo0 fo0Var2 = this.c;
        if (i == 0) {
            hnfVar.setAlpha(nm.V1(0.5f, 1.0f, fo0Var.e) * fo0Var2.e);
            hnfVar.setScaleX(nm.V1(0.3f, 1.0f, f));
            hnfVar.setScaleY(nm.V1(0.3f, 1.0f, f));
            hnfVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            hnfVar.setAlpha(nm.V1(0.5f, 1.0f, fo0Var.e) * fo0Var2.e);
        }
        s45 s45Var = this.f;
        if (s45Var != null) {
            s45Var.run();
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
