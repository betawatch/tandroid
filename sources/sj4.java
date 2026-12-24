// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj4 b;

    public /* synthetic */ sj4(xj4 xj4Var, byte b) {
        this.a = b;
        this.b = xj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xj4 xj4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = xj4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = xj4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
