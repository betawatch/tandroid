// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class mj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj4 b;

    public /* synthetic */ mj4(wj4 wj4Var, byte b) {
        this.a = b;
        this.b = wj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                if (wj4Var.Z == 1 && !wj4Var.a0) {
                    wj4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (wj4Var.j) {
                    if (e41.a) {
                        rk4.b("debug_loading: " + wj4Var.M0.getName() + " pause operation, clear requests");
                    }
                    wj4Var.c(null, false, true);
                    break;
                } else {
                    while (i < wj4Var.H0.size()) {
                        ConnectionsManager.getInstance(wj4Var.S).failNotRunningRequest(((vj4) wj4Var.H0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (wj4Var.Z == 5) {
                    wj4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                wj4Var.G0.clear();
                break;
            case 4:
                wj4Var.j();
                mk4.I(wj4Var.S).e(null, null, null, null, null, wj4Var.s);
                break;
            case 5:
                wj4Var.h(0, false);
                break;
            case 6:
                wj4Var.q(-1);
                break;
            default:
                if (wj4Var.Z != 3) {
                    byte b2 = 2;
                    if (wj4Var.Z != 2) {
                        wj4Var.Z = (byte) 5;
                        mj4 mj4Var = new mj4(wj4Var, b2);
                        rk4.b("cancelRequests with callback");
                        if (wj4Var.H0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < wj4Var.H0.size(); i2++) {
                                vj4 vj4Var = (vj4) wj4Var.H0.get(i2);
                                if (vj4Var.a != 0) {
                                    vj4Var.j = true;
                                    vj4Var.l = new v33(vj4Var, iArr, mj4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    rk4.b("cancelRequests cancel " + vj4Var.a + " with callback");
                                    ConnectionsManager.getInstance(wj4Var.S).cancelRequest(vj4Var.a, true, new qj4(vj4Var, (byte) 1));
                                    int i3 = vj4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + vj4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!wj4Var.j || kx3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(wj4Var.S).discardConnection(wj4Var.v0 ? wj4Var.z0 : wj4Var.U, i4);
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
