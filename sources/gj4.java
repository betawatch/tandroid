// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class gj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj4 b;

    public /* synthetic */ gj4(qj4 qj4Var, byte b) {
        this.a = b;
        this.b = qj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qj4 qj4Var = this.b;
        switch (b) {
            case 0:
                if (qj4Var.Z == 1 && !qj4Var.a0) {
                    qj4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (qj4Var.j) {
                    if (z31.a) {
                        lk4.b("debug_loading: " + qj4Var.M0.getName() + " pause operation, clear requests");
                    }
                    qj4Var.c(null, false, true);
                    break;
                } else {
                    for (int i = 0; i < qj4Var.H0.size(); i++) {
                        ConnectionsManager.getInstance(qj4Var.S).failNotRunningRequest(((pj4) qj4Var.H0.get(i)).a);
                    }
                    break;
                }
            case 2:
                if (qj4Var.Z == 5) {
                    qj4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                qj4Var.G0.clear();
                break;
            case 4:
                qj4Var.j();
                gk4.I(qj4Var.S).e(null, null, null, null, null, qj4Var.s);
                break;
            case 5:
                qj4Var.h(0, false);
                break;
            case 6:
                qj4Var.q(-1);
                break;
            default:
                if (qj4Var.Z != 3) {
                    byte b2 = 2;
                    if (qj4Var.Z != 2) {
                        qj4Var.Z = (byte) 5;
                        gj4 gj4Var = new gj4(qj4Var, b2);
                        lk4.b("cancelRequests with callback");
                        if (qj4Var.H0 != null) {
                            int[] iArr = new int[1];
                            for (int i2 = 0; i2 < qj4Var.H0.size(); i2++) {
                                pj4 pj4Var = (pj4) qj4Var.H0.get(i2);
                                if (pj4Var.a != 0) {
                                    pj4Var.j = true;
                                    pj4Var.l = new o33(pj4Var, iArr, gj4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    lk4.b("cancelRequests cancel " + pj4Var.a + " with callback");
                                    ConnectionsManager.getInstance(qj4Var.S).cancelRequest(pj4Var.a, true, new kj4(pj4Var, (byte) 1));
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
