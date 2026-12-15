// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef4 b;

    public /* synthetic */ ue4(ef4 ef4Var, byte b) {
        this.a = b;
        this.b = ef4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                if (ef4Var.Y == 1 && !ef4Var.Z) {
                    ef4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (ef4Var.j) {
                    if (o21.a) {
                        zf4.b("debug_loading: " + ef4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ef4Var.c(null, false, true);
                    break;
                } else {
                    while (i < ef4Var.G0.size()) {
                        ConnectionsManager.getInstance(ef4Var.R).failNotRunningRequest(((df4) ef4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (ef4Var.Y == 5) {
                    ef4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                ef4Var.F0.clear();
                break;
            case 4:
                ef4Var.j();
                uf4.H(ef4Var.R).e(null, null, null, null, null, ef4Var.r);
                break;
            case 5:
                ef4Var.h(0, false);
                break;
            case 6:
                ef4Var.q(-1);
                break;
            default:
                if (ef4Var.Y != 3) {
                    byte b2 = 2;
                    if (ef4Var.Y != 2) {
                        ef4Var.Y = (byte) 5;
                        ue4 ue4Var = new ue4(ef4Var, b2);
                        zf4.b("cancelRequests with callback");
                        if (ef4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < ef4Var.G0.size(); i2++) {
                                df4 df4Var = (df4) ef4Var.G0.get(i2);
                                if (df4Var.a != 0) {
                                    df4Var.j = true;
                                    df4Var.l = new g33(df4Var, iArr, ue4Var, (byte) 22);
                                    iArr[0] = iArr[0] + 1;
                                    zf4.b("cancelRequests cancel " + df4Var.a + " with callback");
                                    ConnectionsManager.getInstance(ef4Var.R).cancelRequest(df4Var.a, true, new ye4(df4Var, (byte) 1));
                                    int i3 = df4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + df4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!ef4Var.j || mt3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(ef4Var.R).discardConnection(ef4Var.u0 ? ef4Var.y0 : ef4Var.T, i4);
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
