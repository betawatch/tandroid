// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mxb extends cyb {
    public final /* synthetic */ bw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxb(Object obj, bw1 bw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = bw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        zv1 zv1Var = this.m2.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
