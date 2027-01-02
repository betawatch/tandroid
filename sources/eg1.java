// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eg1 extends o8 {
    public final /* synthetic */ pg1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(pg1 pg1Var, dg1 dg1Var) {
        super(dg1Var, -2, -2);
        this.p = pg1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        pg1 pg1Var = this.p;
        if (pg1Var.K0 != this) {
            return;
        }
        w31.e();
        pg1Var.K0 = null;
    }
}
