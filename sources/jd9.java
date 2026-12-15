// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jd9 extends y9a {
    public final /* synthetic */ ld9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd9(ld9 ld9Var, id9 id9Var) {
        super(id9Var);
        this.e = ld9Var;
    }

    @Override // y9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
