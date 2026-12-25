// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi1 b;

    public /* synthetic */ hi1(yi1 yi1Var, byte b) {
        this.a = b;
        this.b = yi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi1 yi1Var = this.b;
        switch (b) {
            case 0:
                yi1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                yi1Var.q1();
                yi1Var.M0 = null;
                break;
            case 1:
                yi1Var.i1(false);
                yi1Var.I.f();
                break;
            default:
                yi1Var.h1();
                break;
        }
    }
}
