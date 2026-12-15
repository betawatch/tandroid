// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ri1 extends caa {
    public final /* synthetic */ ij1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri1(ij1 ij1Var, qi1 qi1Var) {
        super(qi1Var);
        this.e = ij1Var;
    }

    @Override // caa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
