// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg1 b;

    public /* synthetic */ fg1(xg1 xg1Var, byte b) {
        this.a = b;
        this.b = xg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg1 xg1Var = this.b;
        switch (b) {
            case 0:
                xg1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                xg1Var.i1();
                xg1Var.J0 = null;
                break;
            case 1:
                xg1Var.a1(false);
                xg1Var.F.f();
                break;
            default:
                xg1Var.Z0();
                break;
        }
    }
}
