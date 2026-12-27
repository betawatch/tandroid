// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti1 b;

    public /* synthetic */ bi1(ti1 ti1Var, byte b) {
        this.a = b;
        this.b = ti1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti1 ti1Var = this.b;
        switch (b) {
            case 0:
                ti1Var.i1(false);
                ti1Var.I.f();
                break;
            case 1:
                ti1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                ti1Var.q1();
                ti1Var.M0 = null;
                break;
            default:
                ti1Var.h1();
                break;
        }
    }
}
