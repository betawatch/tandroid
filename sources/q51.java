// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ q51(w41 w41Var, byte b) {
        this.a = b;
        this.b = w41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w41 w41Var = this.b;
        switch (b) {
            case 0:
                w41Var.performHapticFeedback(3, 2);
                break;
            default:
                w41Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
