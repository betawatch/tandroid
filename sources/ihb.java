// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ihb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhb b;
    public final /* synthetic */ lp3 c;

    public /* synthetic */ ihb(xhb xhbVar, lp3 lp3Var, byte b) {
        this.a = b;
        this.b = xhbVar;
        this.c = lp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        lp3 lp3Var = this.c;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                if (!xhbVar.h) {
                    xhbVar.f = lp3Var;
                    xhbVar.a();
                    Runnable runnable2 = xhbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (lp3Var != null) {
                    xhb.L = xhbVar.b;
                    xhb.M = lp3Var;
                }
                if (!xhbVar.h) {
                    xhbVar.f = lp3Var;
                    if (lp3Var != null && (runnable = xhbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
