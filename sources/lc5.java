// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lc5 implements z94 {
    public final aa4 a;
    public final aa4 b;
    public final qm0 c;
    public final qm0 d;
    public final qrc e;
    public final kc5 f;
    public boolean h;

    public lc5(qrc qrcVar, kc5 kc5Var) {
        q53 q53Var = q53.h;
        this.a = new aa4(1, this, q53Var, 350L);
        this.b = new aa4(2, this, q53Var, 350L);
        this.c = new qm0(0, this, q53Var, 350L, true);
        this.d = new qm0(3, this, q53Var, 350L, true);
        this.h = true;
        this.e = qrcVar;
        this.f = kc5Var;
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        qrc qrcVar = this.e;
        if (i == 1) {
            qrcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            qrcVar.setTranslationY(this.b.f);
        }
        qm0 qm0Var = this.d;
        qm0 qm0Var2 = this.c;
        if (i == 0) {
            qrcVar.setAlpha(gl.S1(0.5f, 1.0f, qm0Var.e) * qm0Var2.e);
            qrcVar.setScaleX(gl.S1(0.3f, 1.0f, f));
            qrcVar.setScaleY(gl.S1(0.3f, 1.0f, f));
            qrcVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            qrcVar.setAlpha(gl.S1(0.5f, 1.0f, qm0Var.e) * qm0Var2.e);
        }
        kc5 kc5Var = this.f;
        if (kc5Var != null) {
            kc5Var.run();
        }
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
