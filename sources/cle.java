// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cle extends ple {
    public final /* synthetic */ yv1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cle(Object obj, yv1 yv1Var, boolean z) {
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
