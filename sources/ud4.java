// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ud4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd4 b;

    public /* synthetic */ ud4(zd4 zd4Var, byte b) {
        this.a = b;
        this.b = zd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zd4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = zd4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
