// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nyb extends dzb {
    public final /* synthetic */ kw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nyb(Object obj, kw1 kw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = kw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        iw1 iw1Var = this.m2.Da;
        iw1Var.r(iw1Var.f, iw1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
