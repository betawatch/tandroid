// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x21 b;

    public /* synthetic */ h21(x21 x21Var, byte b) {
        this.a = b;
        this.b = x21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x21 x21Var = this.b;
        switch (b) {
            case 0:
                x21Var.onExitTransitionStart();
                break;
            case 1:
                x21Var.onEnterTransitionStart();
                break;
            default:
                try {
                    x21Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
