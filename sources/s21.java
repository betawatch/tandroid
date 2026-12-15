// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
