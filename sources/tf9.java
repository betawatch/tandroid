// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf9 b;

    public /* synthetic */ tf9(zf9 zf9Var, byte b) {
        this.a = b;
        this.b = zf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zf9 zf9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = zf9Var.a;
                if (yf9Var != null) {
                    yf9Var.n();
                    break;
                }
                break;
            case 1:
                zf9Var.c.a(zf9Var.r);
                xf9 xf9Var = zf9Var.d;
                xf9Var.getClass();
                xf9Var.postRunnable(new wf9(xf9Var, (byte) 1));
                zf9Var.d = null;
                break;
            default:
                zf9Var.c.q(zf9Var.y);
                break;
        }
    }
}
