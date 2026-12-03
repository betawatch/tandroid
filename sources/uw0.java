// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw0 implements p32, wx4, md {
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

    @Override // wx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= ol.M(20.0f));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.m(false);
    }
}
