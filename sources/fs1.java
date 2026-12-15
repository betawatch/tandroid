// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs1 b;

    public /* synthetic */ fs1(gs1 gs1Var, byte b) {
        this.a = b;
        this.b = gs1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gs1 gs1Var = this.b;
        switch (b) {
            case 0:
                gs1Var.W = null;
                gw1 gw1Var = gs1Var.X;
                if (gw1Var.ja != -1) {
                    gw1Var.getNotificationCenter().j(gw1Var.ja);
                    gw1Var.ja = -1;
                }
                if (o21.a) {
                    bg4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                gs1Var.W = null;
                gw1 gw1Var2 = gs1Var.X;
                if (gw1Var2.ja != -1) {
                    gw1Var2.getNotificationCenter().j(gw1Var2.ja);
                    gw1Var2.ja = -1;
                }
                if (o21.a) {
                    bg4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
