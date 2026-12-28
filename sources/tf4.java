// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class tf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf4 b;

    public /* synthetic */ tf4(yf4 yf4Var, byte b) {
        this.a = b;
        this.b = yf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yf4 yf4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = yf4Var.m;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = yf4Var.m;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
