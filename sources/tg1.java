// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tg1 extends o8 {
    public final /* synthetic */ hh1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg1(hh1 hh1Var, sg1 sg1Var) {
        super(sg1Var, -2, -2);
        this.p = hh1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        hh1 hh1Var = this.p;
        if (hh1Var.H0 != this) {
            return;
        }
        e41.e();
        hh1Var.H0 = null;
    }
}
