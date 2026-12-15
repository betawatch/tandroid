// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nc8 extends baa {
    public final /* synthetic */ qc8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc8(qc8 qc8Var, mc8 mc8Var) {
        super(mc8Var);
        this.e = qc8Var;
    }

    @Override // baa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
