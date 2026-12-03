// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class td4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd4 b;

    public /* synthetic */ td4(yd4 yd4Var, byte b) {
        this.a = b;
        this.b = yd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd4 yd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = yd4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = yd4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
