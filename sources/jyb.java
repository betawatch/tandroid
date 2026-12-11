// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jyb extends zyb {
    public final /* synthetic */ hw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jyb(Object obj, hw1 hw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = hw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        fw1 fw1Var = this.m2.Ha;
        fw1Var.r(fw1Var.f, fw1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
