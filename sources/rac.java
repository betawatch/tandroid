// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rac extends hbc {
    public final /* synthetic */ yx1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rac(Object obj, yx1 yx1Var, boolean z) {
        super(obj, null, true);
        this.p2 = yx1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        wx1 wx1Var = this.p2.Ma;
        wx1Var.s(wx1Var.f, wx1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
