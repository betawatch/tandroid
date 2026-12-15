// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class md9 extends baa {
    public final /* synthetic */ od9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md9(od9 od9Var, ld9 ld9Var) {
        super(ld9Var);
        this.e = od9Var;
    }

    @Override // baa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
