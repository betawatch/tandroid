// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ac4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc4 b;

    public /* synthetic */ ac4(kc4 kc4Var, byte b) {
        this.a = b;
        this.b = kc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        kc4 kc4Var = this.b;
        switch (b) {
            case 0:
                if (kc4Var.Y == 1 && !kc4Var.Z) {
                    kc4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (kc4Var.j) {
                    if (f21.a) {
                        fd4.b("debug_loading: " + kc4Var.L0.getName() + " pause operation, clear requests");
                    }
                    kc4Var.c(null, false, true);
                    break;
                } else {
                    while (i < kc4Var.G0.size()) {
                        ConnectionsManager.getInstance(kc4Var.R).failNotRunningRequest(((jc4) kc4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (kc4Var.Y == 5) {
                    kc4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                kc4Var.F0.clear();
                break;
            case 4:
                kc4Var.j();
                ad4.G(kc4Var.R).e(null, null, null, null, null, kc4Var.r);
                break;
            case 5:
                kc4Var.h(0, false);
                break;
            case 6:
                kc4Var.q(-1);
                break;
            default:
                if (kc4Var.Y != 3) {
                    byte b2 = 2;
                    if (kc4Var.Y != 2) {
                        kc4Var.Y = (byte) 5;
                        ac4 ac4Var = new ac4(kc4Var, b2);
                        fd4.b("cancelRequests with callback");
                        if (kc4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < kc4Var.G0.size(); i2++) {
                                jc4 jc4Var = (jc4) kc4Var.G0.get(i2);
                                if (jc4Var.a != 0) {
                                    jc4Var.j = true;
                                    jc4Var.l = new iw2(jc4Var, iArr, ac4Var, (byte) 25);
                                    iArr[0] = iArr[0] + 1;
                                    fd4.b("cancelRequests cancel " + jc4Var.a + " with callback");
                                    ConnectionsManager.getInstance(kc4Var.R).cancelRequest(jc4Var.a, true, new ec4(jc4Var, (byte) 1));
                                    int i3 = jc4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + jc4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!kc4Var.j || wr3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(kc4Var.R).discardConnection(kc4Var.u0 ? kc4Var.y0 : kc4Var.T, i4);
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
