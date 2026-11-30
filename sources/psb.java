// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class psb extends ftb {
    public final /* synthetic */ cv1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public psb(Object obj, cv1 cv1Var, boolean z) {
        super(obj, null, true);
        this.m2 = cv1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        av1 av1Var = this.m2.Ca;
        av1Var.q(av1Var.f, av1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
