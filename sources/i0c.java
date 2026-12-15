// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i0c extends y0c {
    public final /* synthetic */ gw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0c(Object obj, gw1 gw1Var, boolean z) {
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
