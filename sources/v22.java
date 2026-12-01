// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v22 implements ed, c32, cx4 {
    public final /* synthetic */ e32 a;

    public /* synthetic */ v22(e32 e32Var) {
        this.a = e32Var;
    }

    @Override // c32
    public final void c(boolean z) {
        e32 e32Var = this.a;
        if (e32Var.c0()) {
            return;
        }
        e32Var.U.d(0.0f);
    }

    @Override // cx4
    public final Object i(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= gl.M(20.0f));
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.d.dismiss();
    }
}
