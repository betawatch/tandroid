// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cvb extends svb {
    public final /* synthetic */ ov1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvb(Object obj, ov1 ov1Var, boolean z) {
        super(obj, null, true);
        this.m2 = ov1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        mv1 mv1Var = this.m2.Da;
        mv1Var.q(mv1Var.f, mv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
