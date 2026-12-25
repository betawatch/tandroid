// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt1 b;

    public /* synthetic */ ut1(vt1 vt1Var, byte b) {
        this.a = b;
        this.b = vt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vt1 vt1Var = this.b;
        switch (b) {
            case 0:
                vt1Var.W = null;
                wx1 wx1Var = vt1Var.X;
                if (wx1Var.pa != -1) {
                    wx1Var.getNotificationCenter().j(wx1Var.pa);
                    wx1Var.pa = -1;
                }
                if (e41.a) {
                    rk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                vt1Var.W = null;
                wx1 wx1Var2 = vt1Var.X;
                if (wx1Var2.pa != -1) {
                    wx1Var2.getNotificationCenter().j(wx1Var2.pa);
                    wx1Var2.pa = -1;
                }
                if (e41.a) {
                    rk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
