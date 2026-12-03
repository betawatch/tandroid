// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class pd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd4 b;

    public /* synthetic */ pd4(zd4 zd4Var, byte b) {
        this.a = b;
        this.b = zd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                if (zd4Var.Y == 1 && !zd4Var.Z) {
                    zd4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (zd4Var.j) {
                    if (d21.a) {
                        ue4.b("debug_loading: " + zd4Var.L0.getName() + " pause operation, clear requests");
                    }
                    zd4Var.c(null, false, true);
                    break;
                } else {
                    while (i < zd4Var.G0.size()) {
                        ConnectionsManager.getInstance(zd4Var.R).failNotRunningRequest(((yd4) zd4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (zd4Var.Y == 5) {
                    zd4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                zd4Var.F0.clear();
                break;
            case 4:
                zd4Var.j();
                pe4.H(zd4Var.R).e(null, null, null, null, null, zd4Var.r);
                break;
            case 5:
                zd4Var.h(0, false);
                break;
            case 6:
                zd4Var.q(-1);
                break;
            default:
                if (zd4Var.Y != 3) {
                    byte b2 = 2;
                    if (zd4Var.Y != 2) {
                        zd4Var.Y = (byte) 5;
                        pd4 pd4Var = new pd4(zd4Var, b2);
                        ue4.b("cancelRequests with callback");
                        if (zd4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < zd4Var.G0.size(); i2++) {
                                yd4 yd4Var = (yd4) zd4Var.G0.get(i2);
                                if (yd4Var.a != 0) {
                                    yd4Var.j = true;
                                    yd4Var.l = new dx2(yd4Var, iArr, pd4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    ue4.b("cancelRequests cancel " + yd4Var.a + " with callback");
                                    ConnectionsManager.getInstance(zd4Var.R).cancelRequest(yd4Var.a, true, new td4(yd4Var, (byte) 1));
                                    int i3 = yd4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + yd4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!zd4Var.j || qs3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(zd4Var.R).discardConnection(zd4Var.u0 ? zd4Var.y0 : zd4Var.T, i4);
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
