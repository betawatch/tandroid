// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh1 b;

    public /* synthetic */ ug1(jh1 jh1Var, byte b) {
        this.a = b;
        this.b = jh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jh1 jh1Var = this.b;
        switch (b) {
            case 0:
                jh1Var.i1(false);
                jh1Var.I.f();
                break;
            case 1:
                jh1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                jh1Var.q1();
                jh1Var.M0 = null;
                break;
            default:
                jh1Var.h1();
                break;
        }
    }
}
