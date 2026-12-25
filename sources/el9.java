// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class el9 extends oia {
    public final /* synthetic */ gl9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el9(gl9 gl9Var, dl9 dl9Var) {
        super(dl9Var);
        this.e = gl9Var;
    }

    @Override // oia, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
