// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kc8 extends y9a {
    public final /* synthetic */ nc8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc8(nc8 nc8Var, jc8 jc8Var) {
        super(jc8Var);
        this.e = nc8Var;
    }

    @Override // y9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
