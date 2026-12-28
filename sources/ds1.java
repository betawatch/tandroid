// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es1 b;

    public /* synthetic */ ds1(es1 es1Var, byte b) {
        this.a = b;
        this.b = es1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        es1 es1Var = this.b;
        switch (b) {
            case 0:
                es1Var.W = null;
                yv1 yv1Var = es1Var.X;
                if (yv1Var.qa != -1) {
                    yv1Var.getNotificationCenter().j(yv1Var.qa);
                    yv1Var.qa = -1;
                }
                if (y21.a) {
                    tg4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                es1Var.W = null;
                yv1 yv1Var2 = es1Var.X;
                if (yv1Var2.qa != -1) {
                    yv1Var2.getNotificationCenter().j(yv1Var2.qa);
                    yv1Var2.qa = -1;
                }
                if (y21.a) {
                    tg4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
