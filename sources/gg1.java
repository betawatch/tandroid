// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg1 b;

    public /* synthetic */ gg1(vg1 vg1Var, byte b) {
        this.a = b;
        this.b = vg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vg1 vg1Var = this.b;
        switch (b) {
            case 0:
                vg1Var.i1(false);
                vg1Var.I.f();
                break;
            case 1:
                vg1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                vg1Var.q1();
                vg1Var.M0 = null;
                break;
            default:
                vg1Var.h1();
                break;
        }
    }
}
