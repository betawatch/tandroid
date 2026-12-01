// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class uc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed4 b;

    public /* synthetic */ uc4(ed4 ed4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                if (ed4Var.Y == 1 && !ed4Var.Z) {
                    ed4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (ed4Var.j) {
                    if (r11.a) {
                        zd4.b("debug_loading: " + ed4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ed4Var.c(null, false, true);
                    break;
                } else {
                    while (i < ed4Var.G0.size()) {
                        ConnectionsManager.getInstance(ed4Var.R).failNotRunningRequest(((dd4) ed4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (ed4Var.Y == 5) {
                    ed4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                ed4Var.F0.clear();
                break;
            case 4:
                ed4Var.j();
                ud4.H(ed4Var.R).e(null, null, null, null, null, ed4Var.r);
                break;
            case 5:
                ed4Var.h(0, false);
                break;
            case 6:
                ed4Var.q(-1);
                break;
            default:
                if (ed4Var.Y != 3) {
                    byte b2 = 2;
                    if (ed4Var.Y != 2) {
                        ed4Var.Y = (byte) 5;
                        uc4 uc4Var = new uc4(ed4Var, b2);
                        zd4.b("cancelRequests with callback");
                        if (ed4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < ed4Var.G0.size(); i2++) {
                                dd4 dd4Var = (dd4) ed4Var.G0.get(i2);
                                if (dd4Var.a != 0) {
                                    dd4Var.j = true;
                                    dd4Var.l = new kw2(dd4Var, iArr, uc4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    zd4.b("cancelRequests cancel " + dd4Var.a + " with callback");
                                    ConnectionsManager.getInstance(ed4Var.R).cancelRequest(dd4Var.a, true, new yc4(dd4Var, (byte) 1));
                                    int i3 = dd4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + dd4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!ed4Var.j || wr3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(ed4Var.R).discardConnection(ed4Var.u0 ? ed4Var.y0 : ed4Var.T, i4);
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
