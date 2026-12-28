// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx0 implements n32, f05, re {
    public final /* synthetic */ ny0 a;

    public /* synthetic */ nx0(ny0 ny0Var) {
        this.a = ny0Var;
    }

    @Override // n32
    public final void d(boolean z) {
        ny0 ny0Var = this.a;
        if (ny0Var.i0 && z) {
            return;
        }
        ny0Var.m(true);
    }

    @Override // f05
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= nm.M(20.0f));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.m(false);
    }
}
