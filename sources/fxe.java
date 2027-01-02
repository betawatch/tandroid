// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fxe extends oxe {
    public final /* synthetic */ ku1 p2;
    public final /* synthetic */ boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxe(Object obj, ku1 ku1Var, boolean z) {
        super(obj, null, true);
        this.p2 = ku1Var;
        this.q2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        iu1 iu1Var = this.p2.Na;
        iu1Var.s(iu1Var.f, iu1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
