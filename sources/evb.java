// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class evb extends uvb {
    public final /* synthetic */ ov1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evb(Object obj, ov1 ov1Var, boolean z) {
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
