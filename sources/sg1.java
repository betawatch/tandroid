// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sg1 extends o8 {
    public final /* synthetic */ fh1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg1(fh1 fh1Var, rg1 rg1Var) {
        super(rg1Var, -2, -2);
        this.p = fh1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        fh1 fh1Var = this.p;
        if (fh1Var.H0 != this) {
            return;
        }
        b41.e();
        fh1Var.H0 = null;
    }
}
