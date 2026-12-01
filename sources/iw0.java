// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
