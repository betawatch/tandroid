// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
