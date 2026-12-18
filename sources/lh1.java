// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci1 b;

    public /* synthetic */ lh1(ci1 ci1Var, byte b) {
        this.a = b;
        this.b = ci1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ci1 ci1Var = this.b;
        switch (b) {
            case 0:
                ci1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                ci1Var.q1();
                ci1Var.M0 = null;
                break;
            case 1:
                ci1Var.i1(false);
                ci1Var.I.f();
                break;
            default:
                ci1Var.h1();
                break;
        }
    }
}
