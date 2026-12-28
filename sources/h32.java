// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h32 implements re, n32, f05 {
    public final /* synthetic */ p32 a;

    public /* synthetic */ h32(p32 p32Var) {
        this.a = p32Var;
    }

    @Override // n32
    public final void d(boolean z) {
        p32 p32Var = this.a;
        if (p32Var.d0()) {
            return;
        }
        p32Var.a0.d(0.0f);
    }

    @Override // f05
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= nm.M(20.0f));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.d.dismiss();
    }
}
