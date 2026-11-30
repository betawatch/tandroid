// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hh1 extends o3a {
    public final /* synthetic */ yh1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(yh1 yh1Var, gh1 gh1Var) {
        super(gh1Var);
        this.e = yh1Var;
    }

    @Override // o3a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
