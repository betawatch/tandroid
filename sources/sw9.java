// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw9 b;

    public /* synthetic */ sw9(vw9 vw9Var, byte b) {
        this.a = b;
        this.b = vw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vw9 vw9Var = this.b;
        switch (b) {
            case 0:
                vw9Var.c();
                break;
            default:
                vw9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(h63.h).setDuration(280L).start();
                vw9Var.c = System.currentTimeMillis();
                vw9Var.invalidate();
                try {
                    vw9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                nm.i3(vw9Var.h, 59500L);
                break;
        }
    }
}
