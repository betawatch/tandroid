// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p8c extends f9c {
    public final /* synthetic */ zw1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8c(Object obj, zw1 zw1Var, boolean z) {
        super(obj, null, true);
        this.p2 = zw1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        xw1 xw1Var = this.p2.Ka;
        xw1Var.r(xw1Var.f, xw1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
