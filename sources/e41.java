// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u41 b;

    public /* synthetic */ e41(u41 u41Var, byte b) {
        this.a = b;
        this.b = u41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u41 u41Var = this.b;
        switch (b) {
            case 0:
                u41Var.onExitTransitionStart();
                break;
            case 1:
                u41Var.onEnterTransitionStart();
                break;
            default:
                try {
                    u41Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
