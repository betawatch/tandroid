// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iw0 implements c32, bx4, ed {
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

    @Override // bx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= gl.M(20.0f));
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.m(false);
    }
}
