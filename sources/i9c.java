// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i9c extends y9c {
    public final /* synthetic */ wx1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9c(Object obj, wx1 wx1Var, boolean z) {
        super(obj, null, true);
        this.p2 = wx1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        ux1 ux1Var = this.p2.Ma;
        ux1Var.s(ux1Var.f, ux1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
