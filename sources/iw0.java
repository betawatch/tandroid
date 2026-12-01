// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iw0 implements c32, cx4, ed {
    public final /* synthetic */ ix0 a;

    public /* synthetic */ iw0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override // c32
    public final void c(boolean z) {
        ix0 ix0Var = this.a;
        if (ix0Var.f0 && z) {
            return;
        }
        ix0Var.m(true);
    }

    @Override // cx4
    public final Object i(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= gl.M(20.0f));
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.m(false);
    }
}
