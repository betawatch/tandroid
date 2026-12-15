// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nd9 extends caa {
    public final /* synthetic */ pd9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd9(pd9 pd9Var, md9 md9Var) {
        super(md9Var);
        this.e = pd9Var;
    }

    @Override // caa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
