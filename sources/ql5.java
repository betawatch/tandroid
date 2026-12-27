// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ql5 implements ag4 {
    public final bg4 a;
    public final bg4 b;
    public final bp0 c;
    public final bp0 d;
    public final ate e;
    public final lb5 f;
    public boolean h;

    public ql5(ate ateVar, lb5 lb5Var) {
        d93 d93Var = d93.h;
        this.a = new bg4(1, this, d93Var, 350L);
        this.b = new bg4(2, this, d93Var, 350L);
        this.c = new bp0(0, this, d93Var, 350L, true);
        this.d = new bp0(3, this, d93Var, 350L, true);
        this.h = true;
        this.e = ateVar;
        this.f = lb5Var;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        ate ateVar = this.e;
        if (i == 1) {
            ateVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            ateVar.setTranslationY(this.b.f);
        }
        bp0 bp0Var = this.d;
        bp0 bp0Var2 = this.c;
        if (i == 0) {
            ateVar.setAlpha(an.V1(0.5f, 1.0f, bp0Var.e) * bp0Var2.e);
            ateVar.setScaleX(an.V1(0.3f, 1.0f, f));
            ateVar.setScaleY(an.V1(0.3f, 1.0f, f));
            ateVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            ateVar.setAlpha(an.V1(0.5f, 1.0f, bp0Var.e) * bp0Var2.e);
        }
        lb5 lb5Var = this.f;
        if (lb5Var != null) {
            lb5Var.run();
        }
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
