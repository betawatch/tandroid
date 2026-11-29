// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ctb extends stb {
    public final /* synthetic */ zv1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctb(Object obj, zv1 zv1Var, boolean z) {
        super(obj, null, true);
        this.m2 = zv1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        xv1 xv1Var = this.m2.Ca;
        xv1Var.q(xv1Var.f, xv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
