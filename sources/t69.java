// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t69 extends o3a {
    public final /* synthetic */ v69 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t69(v69 v69Var, s69 s69Var) {
        super(s69Var);
        this.e = v69Var;
    }

    @Override // o3a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
