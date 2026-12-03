// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw0 implements p32, vx4, md {
    public final /* synthetic */ ux0 a;

    public /* synthetic */ uw0(ux0 ux0Var) {
        this.a = ux0Var;
    }

    @Override // p32
    public final void c(boolean z) {
        ux0 ux0Var = this.a;
        if (ux0Var.f0 && z) {
            return;
        }
        ux0Var.m(true);
    }

    @Override // vx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= ol.M(20.0f));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.m(false);
    }
}
