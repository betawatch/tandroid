// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                yv1 yv1Var = gs1Var.X;
                if (yv1Var.qa != -1) {
                    yv1Var.getNotificationCenter().j(yv1Var.qa);
                    yv1Var.qa = -1;
                }
                if (z21.a) {
                    ug4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                gs1Var.W = null;
                yv1 yv1Var2 = gs1Var.X;
                if (yv1Var2.qa != -1) {
                    yv1Var2.getNotificationCenter().j(yv1Var2.qa);
                    yv1Var2.qa = -1;
                }
                if (z21.a) {
                    ug4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
