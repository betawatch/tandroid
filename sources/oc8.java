// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oc8 extends caa {
    public final /* synthetic */ rc8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc8(rc8 rc8Var, nc8 nc8Var) {
        super(nc8Var);
        this.e = rc8Var;
    }

    @Override // caa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
