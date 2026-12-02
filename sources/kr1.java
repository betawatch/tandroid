// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                ov1 ov1Var = lr1Var.X;
                if (ov1Var.ga != -1) {
                    ov1Var.getNotificationCenter().j(ov1Var.ga);
                    ov1Var.ga = -1;
                }
                if (r11.a) {
                    zd4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                lr1Var.W = null;
                ov1 ov1Var2 = lr1Var.X;
                if (ov1Var2.ga != -1) {
                    ov1Var2.getNotificationCenter().j(ov1Var2.ga);
                    ov1Var2.ga = -1;
                }
                if (r11.a) {
                    zd4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
