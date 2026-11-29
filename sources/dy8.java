// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy8 b;

    public /* synthetic */ dy8(hy8 hy8Var, byte b) {
        this.a = b;
        this.b = hy8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hy8 hy8Var = this.b;
        switch (b) {
            case 0:
                if (!hy8Var.T && !hy8Var.S) {
                    hy8Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!hy8Var.T && !hy8Var.S) {
                    ul0.c(hy8Var.F, hy8Var.h);
                    hy8Var.G.d();
                    kuc kucVar = hy8Var.r;
                    dy8 dy8Var = new dy8(hy8Var, (byte) 0);
                    euc eucVar = kucVar.E;
                    if (eucVar == null) {
                        dy8Var.run();
                        break;
                    } else if (eucVar.b == null) {
                        eucVar.d = dy8Var;
                        break;
                    } else {
                        dy8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
