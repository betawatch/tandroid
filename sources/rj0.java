// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak0 b;

    public /* synthetic */ rj0(ak0 ak0Var, byte b) {
        this.a = b;
        this.b = ak0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ak0 ak0Var = this.b;
        switch (b) {
            case 0:
                lk0 lk0Var = ak0Var.m0;
                vzd vzdVar = lk0Var.c;
                if (vzdVar == null) {
                    vzdVar = new ik0();
                    lk0Var.c = vzdVar;
                }
                vzdVar.b();
                break;
            default:
                ak0Var.m0.u = false;
                break;
        }
    }
}
