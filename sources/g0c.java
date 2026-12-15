// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g0c extends w0c {
    public final /* synthetic */ gw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0c(Object obj, gw1 gw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = gw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        ew1 ew1Var = this.m2.Ga;
        ew1Var.r(ew1Var.f, ew1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
