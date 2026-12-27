// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui1 b;

    public /* synthetic */ ci1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                ui1Var.i1(false);
                ui1Var.I.f();
                break;
            case 1:
                ui1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                ui1Var.q1();
                ui1Var.M0 = null;
                break;
            default:
                ui1Var.h1();
                break;
        }
    }
}
