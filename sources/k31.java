// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a41 b;

    public /* synthetic */ k31(a41 a41Var, byte b) {
        this.a = b;
        this.b = a41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a41 a41Var = this.b;
        switch (b) {
            case 0:
                a41Var.onExitTransitionStart();
                break;
            case 1:
                a41Var.onEnterTransitionStart();
                break;
            default:
                try {
                    a41Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
