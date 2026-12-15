// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ri1 extends baa {
    public final /* synthetic */ ij1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri1(ij1 ij1Var, qi1 qi1Var) {
        super(qi1Var);
        this.e = ij1Var;
    }

    @Override // baa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
