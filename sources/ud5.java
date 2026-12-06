// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ud5 implements wa4 {
    public final xa4 a;
    public final xa4 b;
    public final in0 c;
    public final in0 d;
    public final juc e;
    public final dd5 f;
    public boolean h;

    public ud5(juc jucVar, dd5 dd5Var) {
        n63 n63Var = n63.h;
        this.a = new xa4(1, this, n63Var, 350L);
        this.b = new xa4(2, this, n63Var, 350L);
        this.c = new in0(0, this, n63Var, 350L, true);
        this.d = new in0(3, this, n63Var, 350L, true);
        this.h = true;
        this.e = jucVar;
        this.f = dd5Var;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        juc jucVar = this.e;
        if (i == 1) {
            jucVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            jucVar.setTranslationY(this.b.f);
        }
        in0 in0Var = this.d;
        in0 in0Var2 = this.c;
        if (i == 0) {
            jucVar.setAlpha(ul.T1(0.5f, 1.0f, in0Var.e) * in0Var2.e);
            jucVar.setScaleX(ul.T1(0.3f, 1.0f, f));
            jucVar.setScaleY(ul.T1(0.3f, 1.0f, f));
            jucVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            jucVar.setAlpha(ul.T1(0.5f, 1.0f, in0Var.e) * in0Var2.e);
        }
        dd5 dd5Var = this.f;
        if (dd5Var != null) {
            dd5Var.run();
        }
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
