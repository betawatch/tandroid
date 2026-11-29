// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg1 b;

    public /* synthetic */ eg1(wg1 wg1Var, byte b) {
        this.a = b;
        this.b = wg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wg1 wg1Var = this.b;
        switch (b) {
            case 0:
                wg1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                wg1Var.i1();
                wg1Var.J0 = null;
                break;
            case 1:
                wg1Var.a1(false);
                wg1Var.F.f();
                break;
            default:
                wg1Var.Z0();
                break;
        }
    }
}
