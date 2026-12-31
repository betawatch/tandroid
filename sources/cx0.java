// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class cx0 implements k22, qx4, te {
    public final /* synthetic */ cy0 a;

    public /* synthetic */ cx0(cy0 cy0Var) {
        this.a = cy0Var;
    }

    @Override // k22
    public final void d(boolean z) {
        cy0 cy0Var = this.a;
        if (cy0Var.i0 && z) {
            return;
        }
        cy0Var.m(true);
    }

    @Override // qx4
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= pm.M(20.0f));
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        this.a.m(false);
    }
}
