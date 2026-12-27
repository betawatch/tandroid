// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ol5 implements zf4 {
    public final ag4 a;
    public final ag4 b;
    public final bp0 c;
    public final bp0 d;
    public final lre e;
    public final kb5 f;
    public boolean h;

    public ol5(lre lreVar, kb5 kb5Var) {
        c93 c93Var = c93.h;
        this.a = new ag4(1, this, c93Var, 350L);
        this.b = new ag4(2, this, c93Var, 350L);
        this.c = new bp0(0, this, c93Var, 350L, true);
        this.d = new bp0(3, this, c93Var, 350L, true);
        this.h = true;
        this.e = lreVar;
        this.f = kb5Var;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        lre lreVar = this.e;
        if (i == 1) {
            lreVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            lreVar.setTranslationY(this.b.f);
        }
        bp0 bp0Var = this.d;
        bp0 bp0Var2 = this.c;
        if (i == 0) {
            lreVar.setAlpha(an.V1(0.5f, 1.0f, bp0Var.e) * bp0Var2.e);
            lreVar.setScaleX(an.V1(0.3f, 1.0f, f));
            lreVar.setScaleY(an.V1(0.3f, 1.0f, f));
            lreVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            lreVar.setAlpha(an.V1(0.5f, 1.0f, bp0Var.e) * bp0Var2.e);
        }
        kb5 kb5Var = this.f;
        if (kb5Var != null) {
            kb5Var.run();
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
