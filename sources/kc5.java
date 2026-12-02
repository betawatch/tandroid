// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kc5 implements y94 {
    public final z94 a;
    public final z94 b;
    public final qm0 c;
    public final qm0 d;
    public final src e;
    public final tb5 f;
    public boolean h;

    public kc5(src srcVar, tb5 tb5Var) {
        q53 q53Var = q53.h;
        this.a = new z94(1, this, q53Var, 350L);
        this.b = new z94(2, this, q53Var, 350L);
        this.c = new qm0(0, this, q53Var, 350L, true);
        this.d = new qm0(3, this, q53Var, 350L, true);
        this.h = true;
        this.e = srcVar;
        this.f = tb5Var;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        src srcVar = this.e;
        if (i == 1) {
            srcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            srcVar.setTranslationY(this.b.f);
        }
        qm0 qm0Var = this.d;
        qm0 qm0Var2 = this.c;
        if (i == 0) {
            srcVar.setAlpha(gl.S1(0.5f, 1.0f, qm0Var.e) * qm0Var2.e);
            srcVar.setScaleX(gl.S1(0.3f, 1.0f, f));
            srcVar.setScaleY(gl.S1(0.3f, 1.0f, f));
            srcVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            srcVar.setAlpha(gl.S1(0.5f, 1.0f, qm0Var.e) * qm0Var2.e);
        }
        tb5 tb5Var = this.f;
        if (tb5Var != null) {
            tb5Var.run();
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
