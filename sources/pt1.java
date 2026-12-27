// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt1 b;

    public /* synthetic */ pt1(qt1 qt1Var, byte b) {
        this.a = b;
        this.b = qt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt1 qt1Var = this.b;
        switch (b) {
            case 0:
                qt1Var.W = null;
                qx1 qx1Var = qt1Var.X;
                if (qx1Var.qa != -1) {
                    qx1Var.getNotificationCenter().j(qx1Var.qa);
                    qx1Var.qa = -1;
                }
                if (z31.a) {
                    lk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                qt1Var.W = null;
                qx1 qx1Var2 = qt1Var.X;
                if (qx1Var2.qa != -1) {
                    qx1Var2.getNotificationCenter().j(qx1Var2.qa);
                    qx1Var2.qa = -1;
                }
                if (z31.a) {
                    lk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
