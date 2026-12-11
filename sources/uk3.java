// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uk3 extends u8a {
    public final /* synthetic */ am3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(am3 am3Var, tk3 tk3Var) {
        super(tk3Var);
        this.e = am3Var;
    }

    @Override // u8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.N0 = null;
    }
}
