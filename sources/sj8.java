// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sj8 extends oia {
    public final /* synthetic */ vj8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj8(vj8 vj8Var, rj8 rj8Var) {
        super(rj8Var);
        this.e = vj8Var;
    }

    @Override // oia, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.s0 = null;
    }
}
