// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj1 b;

    public /* synthetic */ ji1(aj1 aj1Var, byte b) {
        this.a = b;
        this.b = aj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aj1 aj1Var = this.b;
        switch (b) {
            case 0:
                aj1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                aj1Var.q1();
                aj1Var.M0 = null;
                break;
            case 1:
                aj1Var.i1(false);
                aj1Var.I.f();
                break;
            default:
                aj1Var.h1();
                break;
        }
    }
}
