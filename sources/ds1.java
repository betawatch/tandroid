// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                gw1 gw1Var = es1Var.X;
                if (gw1Var.ga != -1) {
                    gw1Var.getNotificationCenter().j(gw1Var.ga);
                    gw1Var.ga = -1;
                }
                if (j21.a) {
                    if4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                es1Var.W = null;
                gw1 gw1Var2 = es1Var.X;
                if (gw1Var2.ga != -1) {
                    gw1Var2.getNotificationCenter().j(gw1Var2.ga);
                    gw1Var2.ga = -1;
                }
                if (j21.a) {
                    if4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
