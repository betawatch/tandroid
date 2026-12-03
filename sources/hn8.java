// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn8 b;

    public /* synthetic */ hn8(pn8 pn8Var, boolean z) {
        this.a = (byte) 0;
        this.b = pn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pn8 pn8Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new hn8(pn8Var, (byte) 3));
                md2 md2Var = pn8Var.M;
                if (md2Var != null) {
                    md2Var.setVisibility(0);
                    md2 md2Var2 = pn8Var.M;
                    md2Var2.g6 = null;
                    md2Var2.invalidate();
                }
                vu1 vu1Var = pn8Var.f0;
                if (vu1Var != null) {
                    pl.e3(vu1Var);
                    pn8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                pn8Var.b(false);
                break;
            case 2:
                pn8Var.b(false);
                break;
            default:
                pn8Var.c();
                break;
        }
    }

    public /* synthetic */ hn8(pn8 pn8Var, byte b) {
        this.a = b;
        this.b = pn8Var;
    }
}
