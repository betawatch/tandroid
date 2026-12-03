// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y21 b;

    public /* synthetic */ i21(y21 y21Var, byte b) {
        this.a = b;
        this.b = y21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y21 y21Var = this.b;
        switch (b) {
            case 0:
                y21Var.onExitTransitionStart();
                break;
            case 1:
                y21Var.onEnterTransitionStart();
                break;
            default:
                try {
                    y21Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
