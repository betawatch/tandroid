// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t41 b;

    public /* synthetic */ d41(t41 t41Var, byte b) {
        this.a = b;
        this.b = t41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t41 t41Var = this.b;
        switch (b) {
            case 0:
                t41Var.onExitTransitionStart();
                break;
            case 1:
                t41Var.onEnterTransitionStart();
                break;
            default:
                try {
                    t41Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
