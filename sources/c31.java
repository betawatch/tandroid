// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s31 b;

    public /* synthetic */ c31(s31 s31Var, byte b) {
        this.a = b;
        this.b = s31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s31 s31Var = this.b;
        switch (b) {
            case 0:
                s31Var.onExitTransitionStart();
                break;
            case 1:
                s31Var.onEnterTransitionStart();
                break;
            default:
                try {
                    s31Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
