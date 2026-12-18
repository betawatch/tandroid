// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ki4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui4 b;

    public /* synthetic */ ki4(ui4 ui4Var, byte b) {
        this.a = b;
        this.b = ui4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ui4 ui4Var = this.b;
        switch (b) {
            case 0:
                if (ui4Var.Y == 1 && !ui4Var.Z) {
                    ui4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (ui4Var.j) {
                    if (g31.a) {
                        pj4.b("debug_loading: " + ui4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ui4Var.c(null, false, true);
                    break;
                } else {
                    while (i < ui4Var.G0.size()) {
                        ConnectionsManager.getInstance(ui4Var.R).failNotRunningRequest(((ti4) ui4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (ui4Var.Y == 5) {
                    ui4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                ui4Var.F0.clear();
                break;
            case 4:
                ui4Var.j();
                kj4.H(ui4Var.R).e(null, null, null, null, null, ui4Var.r);
                break;
            case 5:
                ui4Var.h(0, false);
                break;
            case 6:
                ui4Var.q(-1);
                break;
            default:
                if (ui4Var.Y != 3) {
                    byte b2 = 2;
                    if (ui4Var.Y != 2) {
                        ui4Var.Y = (byte) 5;
                        ki4 ki4Var = new ki4(ui4Var, b2);
                        pj4.b("cancelRequests with callback");
                        if (ui4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < ui4Var.G0.size(); i2++) {
                                ti4 ti4Var = (ti4) ui4Var.G0.get(i2);
                                if (ti4Var.a != 0) {
                                    ti4Var.j = true;
                                    ti4Var.l = new l43(ti4Var, iArr, ki4Var, (byte) 22);
                                    iArr[0] = iArr[0] + 1;
                                    pj4.b("cancelRequests cancel " + ti4Var.a + " with callback");
                                    ConnectionsManager.getInstance(ui4Var.R).cancelRequest(ti4Var.a, true, new oi4(ti4Var, (byte) 1));
                                    int i3 = ti4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + ti4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!ui4Var.j || fw3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(ui4Var.R).discardConnection(ui4Var.u0 ? ui4Var.y0 : ui4Var.T, i4);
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
