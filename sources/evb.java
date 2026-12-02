// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
