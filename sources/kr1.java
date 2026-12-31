// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr1 b;

    public /* synthetic */ kr1(lr1 lr1Var, byte b) {
        this.a = b;
        this.b = lr1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lr1 lr1Var = this.b;
        switch (b) {
            case 0:
                lr1Var.W = null;
                wu1 wu1Var = lr1Var.X;
                if (wu1Var.qa != -1) {
                    wu1Var.getNotificationCenter().j(wu1Var.qa);
                    wu1Var.qa = -1;
                }
                if (n21.a) {
                    qe4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                lr1Var.W = null;
                wu1 wu1Var2 = lr1Var.X;
                if (wu1Var2.qa != -1) {
                    wu1Var2.getNotificationCenter().j(wu1Var2.qa);
                    wu1Var2.qa = -1;
                }
                if (n21.a) {
                    qe4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
