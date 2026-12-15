// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih1 b;

    public /* synthetic */ rg1(ih1 ih1Var, byte b) {
        this.a = b;
        this.b = ih1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ih1 ih1Var = this.b;
        switch (b) {
            case 0:
                ih1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                ih1Var.j1();
                ih1Var.J0 = null;
                break;
            case 1:
                ih1Var.b1(false);
                ih1Var.F.f();
                break;
            default:
                ih1Var.a1();
                break;
        }
    }
}
