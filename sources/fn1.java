// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz9 b;

    public /* synthetic */ fn1(wz9 wz9Var, byte b) {
        this.a = b;
        this.b = wz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wz9 wz9Var = this.b;
        switch (b) {
            case 0:
                if (!wz9Var.N) {
                    wz9Var.N = true;
                    wz9Var.a(new fn1(wz9Var, (byte) 2), false);
                    wz9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                wz9Var.dismiss();
                break;
            case 2:
                wz9Var.getClass();
                pl.e3(new fn1(wz9Var, (byte) 4));
                break;
            case 3:
                pl.e3(new fn1(wz9Var, (byte) 5));
                break;
            case 4:
                wz9Var.c();
                break;
            default:
                wz9Var.b();
                break;
        }
    }
}
