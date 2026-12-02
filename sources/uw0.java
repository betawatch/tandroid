// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
