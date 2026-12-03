// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt1 b;

    public /* synthetic */ lt1(mt1 mt1Var, byte b) {
        this.a = b;
        this.b = mt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt1 mt1Var = this.b;
        switch (b) {
            case 0:
                os1 os1Var = mt1Var.I.a0;
                if (os1Var != null) {
                    os1Var.n1();
                    break;
                }
                break;
            default:
                os1 os1Var2 = mt1Var.I.a0;
                if (os1Var2 != null) {
                    os1Var2.U0 = false;
                    pz1 pz1Var = os1Var2.V0;
                    if (pz1Var != null) {
                        pz1Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}
