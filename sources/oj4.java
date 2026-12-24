// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class oj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj4 b;

    public /* synthetic */ oj4(yj4 yj4Var, byte b) {
        this.a = b;
        this.b = yj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        yj4 yj4Var = this.b;
        switch (b) {
            case 0:
                if (yj4Var.Z == 1 && !yj4Var.a0) {
                    yj4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (yj4Var.j) {
                    if (g41.a) {
                        tk4.b("debug_loading: " + yj4Var.M0.getName() + " pause operation, clear requests");
                    }
                    yj4Var.c(null, false, true);
                    break;
                } else {
                    while (i < yj4Var.H0.size()) {
                        ConnectionsManager.getInstance(yj4Var.S).failNotRunningRequest(((xj4) yj4Var.H0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (yj4Var.Z == 5) {
                    yj4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                yj4Var.G0.clear();
                break;
            case 4:
                yj4Var.j();
                ok4.I(yj4Var.S).e(null, null, null, null, null, yj4Var.s);
                break;
            case 5:
                yj4Var.h(0, false);
                break;
            case 6:
                yj4Var.q(-1);
                break;
            default:
                if (yj4Var.Z != 3) {
                    byte b2 = 2;
                    if (yj4Var.Z != 2) {
                        yj4Var.Z = (byte) 5;
                        oj4 oj4Var = new oj4(yj4Var, b2);
                        tk4.b("cancelRequests with callback");
                        if (yj4Var.H0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < yj4Var.H0.size(); i2++) {
                                xj4 xj4Var = (xj4) yj4Var.H0.get(i2);
                                if (xj4Var.a != 0) {
                                    xj4Var.j = true;
                                    xj4Var.l = new x33(xj4Var, iArr, oj4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    tk4.b("cancelRequests cancel " + xj4Var.a + " with callback");
                                    ConnectionsManager.getInstance(yj4Var.S).cancelRequest(xj4Var.a, true, new sj4(xj4Var, (byte) 1));
                                    int i3 = xj4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + xj4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!yj4Var.j || mx3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(yj4Var.S).discardConnection(yj4Var.v0 ? yj4Var.z0 : yj4Var.U, i4);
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
