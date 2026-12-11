// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ge4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;

    public /* synthetic */ ge4(qe4 qe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                if (qe4Var.Y == 1 && !qe4Var.Z) {
                    qe4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (qe4Var.j) {
                    if (o21.a) {
                        lf4.b("debug_loading: " + qe4Var.L0.getName() + " pause operation, clear requests");
                    }
                    qe4Var.c(null, false, true);
                    break;
                } else {
                    while (i < qe4Var.G0.size()) {
                        ConnectionsManager.getInstance(qe4Var.R).failNotRunningRequest(((pe4) qe4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (qe4Var.Y == 5) {
                    qe4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                qe4Var.F0.clear();
                break;
            case 4:
                qe4Var.j();
                gf4.H(qe4Var.R).e(null, null, null, null, null, qe4Var.r);
                break;
            case 5:
                qe4Var.h(0, false);
                break;
            case 6:
                qe4Var.q(-1);
                break;
            default:
                if (qe4Var.Y != 3) {
                    byte b2 = 2;
                    if (qe4Var.Y != 2) {
                        qe4Var.Y = (byte) 5;
                        ge4 ge4Var = new ge4(qe4Var, b2);
                        lf4.b("cancelRequests with callback");
                        if (qe4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < qe4Var.G0.size(); i2++) {
                                pe4 pe4Var = (pe4) qe4Var.G0.get(i2);
                                if (pe4Var.a != 0) {
                                    pe4Var.j = true;
                                    pe4Var.l = new d13(pe4Var, iArr, ge4Var, (byte) 23);
                                    iArr[0] = iArr[0] + 1;
                                    lf4.b("cancelRequests cancel " + pe4Var.a + " with callback");
                                    ConnectionsManager.getInstance(qe4Var.R).cancelRequest(pe4Var.a, true, new ke4(pe4Var, (byte) 1));
                                    int i3 = pe4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + pe4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!qe4Var.j || ys3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(qe4Var.R).discardConnection(qe4Var.u0 ? qe4Var.y0 : qe4Var.T, i4);
                                }
                                i++;
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
