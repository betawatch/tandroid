// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;

    public /* synthetic */ bf4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = gf4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = gf4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
