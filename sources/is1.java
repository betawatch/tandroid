// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js1 b;

    public /* synthetic */ is1(js1 js1Var, byte b) {
        this.a = b;
        this.b = js1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        js1 js1Var = this.b;
        switch (b) {
            case 0:
                js1Var.W = null;
                kw1 kw1Var = js1Var.X;
                if (kw1Var.ga != -1) {
                    kw1Var.getNotificationCenter().j(kw1Var.ga);
                    kw1Var.ga = -1;
                }
                if (o21.a) {
                    mf4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                js1Var.W = null;
                kw1 kw1Var2 = js1Var.X;
                if (kw1Var2.ga != -1) {
                    kw1Var2.getNotificationCenter().j(kw1Var2.ga);
                    kw1Var2.ga = -1;
                }
                if (o21.a) {
                    mf4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
