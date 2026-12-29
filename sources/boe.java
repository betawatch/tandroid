// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class boe extends ooe {
    public final /* synthetic */ yv1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public boe(Object obj, yv1 yv1Var, boolean z) {
        super(obj, null, true);
        this.p2 = yv1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        wv1 wv1Var = this.p2.Na;
        wv1Var.s(wv1Var.f, wv1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
