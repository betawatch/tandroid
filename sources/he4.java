// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class he4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re4 b;

    public /* synthetic */ he4(re4 re4Var, byte b) {
        this.a = b;
        this.b = re4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                if (re4Var.Y == 1 && !re4Var.Z) {
                    re4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (re4Var.j) {
                    if (o21.a) {
                        mf4.b("debug_loading: " + re4Var.L0.getName() + " pause operation, clear requests");
                    }
                    re4Var.c(null, false, true);
                    break;
                } else {
                    while (i < re4Var.G0.size()) {
                        ConnectionsManager.getInstance(re4Var.R).failNotRunningRequest(((qe4) re4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (re4Var.Y == 5) {
                    re4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                re4Var.F0.clear();
                break;
            case 4:
                re4Var.j();
                hf4.H(re4Var.R).e(null, null, null, null, null, re4Var.r);
                break;
            case 5:
                re4Var.h(0, false);
                break;
            case 6:
                re4Var.q(-1);
                break;
            default:
                if (re4Var.Y != 3) {
                    byte b2 = 2;
                    if (re4Var.Y != 2) {
                        re4Var.Y = (byte) 5;
                        he4 he4Var = new he4(re4Var, b2);
                        mf4.b("cancelRequests with callback");
                        if (re4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < re4Var.G0.size(); i2++) {
                                qe4 qe4Var = (qe4) re4Var.G0.get(i2);
                                if (qe4Var.a != 0) {
                                    qe4Var.j = true;
                                    qe4Var.l = new nx2(qe4Var, iArr, he4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    mf4.b("cancelRequests cancel " + qe4Var.a + " with callback");
                                    ConnectionsManager.getInstance(re4Var.R).cancelRequest(qe4Var.a, true, new le4(qe4Var, (byte) 1));
                                    int i3 = qe4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + qe4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!re4Var.j || at3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(re4Var.R).discardConnection(re4Var.u0 ? re4Var.y0 : re4Var.T, i4);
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
