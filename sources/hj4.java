// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class hj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj4 b;

    public /* synthetic */ hj4(rj4 rj4Var, byte b) {
        this.a = b;
        this.b = rj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                if (rj4Var.Z == 1 && !rj4Var.a0) {
                    rj4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (rj4Var.j) {
                    if (a41.a) {
                        mk4.b("debug_loading: " + rj4Var.M0.getName() + " pause operation, clear requests");
                    }
                    rj4Var.c(null, false, true);
                    break;
                } else {
                    for (int i = 0; i < rj4Var.H0.size(); i++) {
                        ConnectionsManager.getInstance(rj4Var.S).failNotRunningRequest(((qj4) rj4Var.H0.get(i)).a);
                    }
                    break;
                }
            case 2:
                if (rj4Var.Z == 5) {
                    rj4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                rj4Var.G0.clear();
                break;
            case 4:
                rj4Var.j();
                hk4.I(rj4Var.S).e(null, null, null, null, null, rj4Var.s);
                break;
            case 5:
                rj4Var.h(0, false);
                break;
            case 6:
                rj4Var.q(-1);
                break;
            default:
                if (rj4Var.Z != 3) {
                    byte b2 = 2;
                    if (rj4Var.Z != 2) {
                        rj4Var.Z = (byte) 5;
                        hj4 hj4Var = new hj4(rj4Var, b2);
                        mk4.b("cancelRequests with callback");
                        if (rj4Var.H0 != null) {
                            int[] iArr = new int[1];
                            for (int i2 = 0; i2 < rj4Var.H0.size(); i2++) {
                                qj4 qj4Var = (qj4) rj4Var.H0.get(i2);
                                if (qj4Var.a != 0) {
                                    qj4Var.j = true;
                                    qj4Var.l = new p33(qj4Var, iArr, hj4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    mk4.b("cancelRequests cancel " + qj4Var.a + " with callback");
                                    ConnectionsManager.getInstance(rj4Var.S).cancelRequest(qj4Var.a, true, new lj4(qj4Var, (byte) 1));
                                }
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
