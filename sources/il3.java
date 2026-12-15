// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class il3 extends baa {
    public final /* synthetic */ om3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il3(om3 om3Var, hl3 hl3Var) {
        super(hl3Var);
        this.e = om3Var;
    }

    @Override // baa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.N0 = null;
    }
}
