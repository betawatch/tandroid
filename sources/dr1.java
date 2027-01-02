// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er1 b;

    public /* synthetic */ dr1(er1 er1Var, byte b) {
        this.a = b;
        this.b = er1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        er1 er1Var = this.b;
        switch (b) {
            case 0:
                er1Var.W = null;
                ku1 ku1Var = er1Var.X;
                if (ku1Var.qa != -1) {
                    ku1Var.getNotificationCenter().j(ku1Var.qa);
                    ku1Var.qa = -1;
                }
                if (i21.a) {
                    xc4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                er1Var.W = null;
                ku1 ku1Var2 = er1Var.X;
                if (ku1Var2.qa != -1) {
                    ku1Var2.getNotificationCenter().j(ku1Var2.qa);
                    ku1Var2.qa = -1;
                }
                if (i21.a) {
                    xc4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
