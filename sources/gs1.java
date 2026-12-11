// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs1 b;

    public /* synthetic */ gs1(hs1 hs1Var, byte b) {
        this.a = b;
        this.b = hs1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs1 hs1Var = this.b;
        switch (b) {
            case 0:
                hs1Var.W = null;
                hw1 hw1Var = hs1Var.X;
                if (hw1Var.ka != -1) {
                    hw1Var.getNotificationCenter().j(hw1Var.ka);
                    hw1Var.ka = -1;
                }
                if (o21.a) {
                    lf4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                hs1Var.W = null;
                hw1 hw1Var2 = hs1Var.X;
                if (hw1Var2.ka != -1) {
                    hw1Var2.getNotificationCenter().j(hw1Var2.ka);
                    hw1Var2.ka = -1;
                }
                if (o21.a) {
                    lf4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
