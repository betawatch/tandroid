// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i31 b;

    public /* synthetic */ s21(i31 i31Var, byte b) {
        this.a = b;
        this.b = i31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i31 i31Var = this.b;
        switch (b) {
            case 0:
                i31Var.onExitTransitionStart();
                break;
            case 1:
                i31Var.onEnterTransitionStart();
                break;
            default:
                try {
                    i31Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
