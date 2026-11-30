// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;

    public /* synthetic */ tb4(dc4 dc4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                if (dc4Var.Y == 1 && !dc4Var.Z) {
                    dc4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (dc4Var.j) {
                    if (g11.a) {
                        yc4.b("debug_loading: " + dc4Var.L0.getName() + " pause operation, clear requests");
                    }
                    dc4Var.c(null, false, true);
                    break;
                } else {
                    while (i < dc4Var.G0.size()) {
                        ConnectionsManager.getInstance(dc4Var.R).failNotRunningRequest(((cc4) dc4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (dc4Var.Y == 5) {
                    dc4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                dc4Var.F0.clear();
                break;
            case 4:
                dc4Var.j();
                tc4.H(dc4Var.R).e(null, null, null, null, null, dc4Var.r);
                break;
            case 5:
                dc4Var.h(0, false);
                break;
            case 6:
                dc4Var.q(-1);
                break;
            default:
                if (dc4Var.Y != 3) {
                    byte b2 = 2;
                    if (dc4Var.Y != 2) {
                        dc4Var.Y = (byte) 5;
                        tb4 tb4Var = new tb4(dc4Var, b2);
                        yc4.b("cancelRequests with callback");
                        if (dc4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < dc4Var.G0.size(); i2++) {
                                cc4 cc4Var = (cc4) dc4Var.G0.get(i2);
                                if (cc4Var.a != 0) {
                                    cc4Var.j = true;
                                    cc4Var.l = new lv2(cc4Var, iArr, tb4Var, (byte) 25);
                                    iArr[0] = iArr[0] + 1;
                                    yc4.b("cancelRequests cancel " + cc4Var.a + " with callback");
                                    ConnectionsManager.getInstance(dc4Var.R).cancelRequest(cc4Var.a, true, new xb4(cc4Var, (byte) 1));
                                    int i3 = cc4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + cc4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!dc4Var.j || zq3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(dc4Var.R).discardConnection(dc4Var.u0 ? dc4Var.y0 : dc4Var.T, i4);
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
