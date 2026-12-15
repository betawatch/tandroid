// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ri1 extends y9a {
    public final /* synthetic */ ij1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri1(ij1 ij1Var, qi1 qi1Var) {
        super(qi1Var);
        this.e = ij1Var;
    }

    @Override // y9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
