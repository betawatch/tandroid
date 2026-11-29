// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z21 b;

    public /* synthetic */ j21(z21 z21Var, byte b) {
        this.a = b;
        this.b = z21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z21 z21Var = this.b;
        switch (b) {
            case 0:
                z21Var.onExitTransitionStart();
                break;
            case 1:
                z21Var.onEnterTransitionStart();
                break;
            default:
                try {
                    z21Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
