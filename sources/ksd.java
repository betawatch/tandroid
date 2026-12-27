// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ksd extends atd {
    public final /* synthetic */ qx1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksd(Object obj, qx1 qx1Var, boolean z) {
        super(obj, null, true);
        this.p2 = qx1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        ox1 ox1Var = this.p2.Na;
        ox1Var.s(ox1Var.f, ox1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
