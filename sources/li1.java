// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class li1 extends o8 {
    public final /* synthetic */ yi1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li1(yi1 yi1Var, ki1 ki1Var) {
        super(ki1Var, -2, -2);
        this.p = yi1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yi1 yi1Var = this.p;
        if (yi1Var.K0 != this) {
            return;
        }
        u51.e();
        yi1Var.K0 = null;
    }
}
