// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
