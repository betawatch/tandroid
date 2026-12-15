// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um8 b;

    public /* synthetic */ sm8(um8 um8Var, byte b) {
        this.a = b;
        this.b = um8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        um8 um8Var = this.b;
        switch (b) {
            case 0:
                um8Var.d.a(false);
                break;
            default:
                Runnable runnable = um8Var.I;
                um8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = um8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
