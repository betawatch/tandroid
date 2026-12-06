// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class txb extends jyb {
    public final /* synthetic */ gw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public txb(Object obj, gw1 gw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = gw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        ew1 ew1Var = this.m2.Da;
        ew1Var.r(ew1Var.f, ew1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
