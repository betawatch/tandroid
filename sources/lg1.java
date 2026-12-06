// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh1 b;

    public /* synthetic */ lg1(dh1 dh1Var, byte b) {
        this.a = b;
        this.b = dh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dh1 dh1Var = this.b;
        switch (b) {
            case 0:
                dh1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                dh1Var.i1();
                dh1Var.J0 = null;
                break;
            case 1:
                dh1Var.a1(false);
                dh1Var.F.f();
                break;
            default:
                dh1Var.Z0();
                break;
        }
    }
}
