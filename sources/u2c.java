// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u2c extends k3c {
    public final /* synthetic */ zv1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2c(Object obj, zv1 zv1Var, boolean z) {
        super(obj, null, true);
        this.m2 = zv1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        xv1 xv1Var = this.m2.Ia;
        xv1Var.q(xv1Var.f, xv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
