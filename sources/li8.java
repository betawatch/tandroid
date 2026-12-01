// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni8 b;

    public /* synthetic */ li8(ni8 ni8Var, byte b) {
        this.a = b;
        this.b = ni8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni8 ni8Var = this.b;
        switch (b) {
            case 0:
                ni8Var.d.a(false);
                break;
            default:
                Runnable runnable = ni8Var.I;
                ni8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ni8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
