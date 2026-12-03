// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class qd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae4 b;

    public /* synthetic */ qd4(ae4 ae4Var, byte b) {
        this.a = b;
        this.b = ae4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                if (ae4Var.Y == 1 && !ae4Var.Z) {
                    ae4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (ae4Var.j) {
                    if (d21.a) {
                        ve4.b("debug_loading: " + ae4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ae4Var.c(null, false, true);
                    break;
                } else {
                    while (i < ae4Var.G0.size()) {
                        ConnectionsManager.getInstance(ae4Var.R).failNotRunningRequest(((zd4) ae4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (ae4Var.Y == 5) {
                    ae4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                ae4Var.F0.clear();
                break;
            case 4:
                ae4Var.j();
                qe4.H(ae4Var.R).e(null, null, null, null, null, ae4Var.r);
                break;
            case 5:
                ae4Var.h(0, false);
                break;
            case 6:
                ae4Var.q(-1);
                break;
            default:
                if (ae4Var.Y != 3) {
                    byte b2 = 2;
                    if (ae4Var.Y != 2) {
                        ae4Var.Y = (byte) 5;
                        qd4 qd4Var = new qd4(ae4Var, b2);
                        ve4.b("cancelRequests with callback");
                        if (ae4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < ae4Var.G0.size(); i2++) {
                                zd4 zd4Var = (zd4) ae4Var.G0.get(i2);
                                if (zd4Var.a != 0) {
                                    zd4Var.j = true;
                                    zd4Var.l = new dx2(zd4Var, iArr, qd4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    ve4.b("cancelRequests cancel " + zd4Var.a + " with callback");
                                    ConnectionsManager.getInstance(ae4Var.R).cancelRequest(zd4Var.a, true, new ud4(zd4Var, (byte) 1));
                                    int i3 = zd4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + zd4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!ae4Var.j || qs3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(ae4Var.R).discardConnection(ae4Var.u0 ? ae4Var.y0 : ae4Var.T, i4);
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
