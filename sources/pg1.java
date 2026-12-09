// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh1 b;

    public /* synthetic */ pg1(hh1 hh1Var, byte b) {
        this.a = b;
        this.b = hh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh1 hh1Var = this.b;
        switch (b) {
            case 0:
                hh1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                hh1Var.i1();
                hh1Var.J0 = null;
                break;
            case 1:
                hh1Var.a1(false);
                hh1Var.F.f();
                break;
            default:
                hh1Var.Z0();
                break;
        }
    }
}
