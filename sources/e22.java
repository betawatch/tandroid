// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e22 implements te, k22, qx4 {
    public final /* synthetic */ m22 a;

    public /* synthetic */ e22(m22 m22Var) {
        this.a = m22Var;
    }

    @Override // k22
    public final void d(boolean z) {
        m22 m22Var = this.a;
        if (m22Var.c0()) {
            return;
        }
        m22Var.a0.d(0.0f);
    }

    @Override // qx4
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= pm.M(20.0f));
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        this.a.d.dismiss();
    }
}
