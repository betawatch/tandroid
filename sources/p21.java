// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f31 b;

    public /* synthetic */ p21(f31 f31Var, byte b) {
        this.a = b;
        this.b = f31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f31 f31Var = this.b;
        switch (b) {
            case 0:
                f31Var.onExitTransitionStart();
                break;
            case 1:
                f31Var.onEnterTransitionStart();
                break;
            default:
                try {
                    f31Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
