// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rg1 extends o8 {
    public final /* synthetic */ fh1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg1(fh1 fh1Var, qg1 qg1Var) {
        super(qg1Var, -2, -2);
        this.p = fh1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        fh1 fh1Var = this.p;
        if (fh1Var.H0 != this) {
            return;
        }
        e41.e();
        fh1Var.H0 = null;
    }
}
