// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hk1 extends oia {
    public final /* synthetic */ yk1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk1(yk1 yk1Var, gk1 gk1Var) {
        super(gk1Var);
        this.e = yk1Var;
    }

    @Override // oia, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
