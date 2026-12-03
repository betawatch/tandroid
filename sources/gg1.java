// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg1 b;

    public /* synthetic */ gg1(yg1 yg1Var, byte b) {
        this.a = b;
        this.b = yg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yg1 yg1Var = this.b;
        switch (b) {
            case 0:
                yg1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                yg1Var.i1();
                yg1Var.J0 = null;
                break;
            case 1:
                yg1Var.a1(false);
                yg1Var.F.f();
                break;
            default:
                yg1Var.Z0();
                break;
        }
    }
}
