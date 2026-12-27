// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt1 b;

    public /* synthetic */ qt1(rt1 rt1Var, byte b) {
        this.a = b;
        this.b = rt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rt1 rt1Var = this.b;
        switch (b) {
            case 0:
                rt1Var.W = null;
                rx1 rx1Var = rt1Var.X;
                if (rx1Var.qa != -1) {
                    rx1Var.getNotificationCenter().j(rx1Var.qa);
                    rx1Var.qa = -1;
                }
                if (a41.a) {
                    mk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                rt1Var.W = null;
                rx1 rx1Var2 = rt1Var.X;
                if (rx1Var2.qa != -1) {
                    rx1Var2.getNotificationCenter().j(rx1Var2.qa);
                    rx1Var2.qa = -1;
                }
                if (a41.a) {
                    mk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
