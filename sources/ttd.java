// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ttd extends jud {
    public final /* synthetic */ rx1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ttd(Object obj, rx1 rx1Var, boolean z) {
        super(obj, null, true);
        this.p2 = rx1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        px1 px1Var = this.p2.Na;
        px1Var.s(px1Var.f, px1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
