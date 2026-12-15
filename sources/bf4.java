// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
