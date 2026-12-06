// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class de4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne4 b;

    public /* synthetic */ de4(ne4 ne4Var, byte b) {
        this.a = b;
        this.b = ne4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                if (ne4Var.Y == 1 && !ne4Var.Z) {
                    ne4Var.q(-1);
                    break;
                }
                break;
            case 1:
                if (ne4Var.j) {
                    if (j21.a) {
                        if4.b("debug_loading: " + ne4Var.L0.getName() + " pause operation, clear requests");
                    }
                    ne4Var.c(null, false, true);
                    break;
                } else {
                    while (i < ne4Var.G0.size()) {
                        ConnectionsManager.getInstance(ne4Var.R).failNotRunningRequest(((me4) ne4Var.G0.get(i)).a);
                        i++;
                    }
                    break;
                }
            case 2:
                if (ne4Var.Y == 5) {
                    ne4Var.h(1, false);
                    break;
                }
                break;
            case 3:
                ne4Var.F0.clear();
                break;
            case 4:
                ne4Var.j();
                df4.H(ne4Var.R).e(null, null, null, null, null, ne4Var.r);
                break;
            case 5:
                ne4Var.h(0, false);
                break;
            case 6:
                ne4Var.q(-1);
                break;
            default:
                if (ne4Var.Y != 3) {
                    byte b2 = 2;
                    if (ne4Var.Y != 2) {
                        ne4Var.Y = (byte) 5;
                        de4 de4Var = new de4(ne4Var, b2);
                        if4.b("cancelRequests with callback");
                        if (ne4Var.G0 != null) {
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[8];
                            for (int i2 = 0; i2 < ne4Var.G0.size(); i2++) {
                                me4 me4Var = (me4) ne4Var.G0.get(i2);
                                if (me4Var.a != 0) {
                                    me4Var.j = true;
                                    me4Var.l = new ix2(me4Var, iArr, de4Var, (byte) 24);
                                    iArr[0] = iArr[0] + 1;
                                    if4.b("cancelRequests cancel " + me4Var.a + " with callback");
                                    ConnectionsManager.getInstance(ne4Var.R).cancelRequest(me4Var.a, true, new he4(me4Var, (byte) 1));
                                    int i3 = me4Var.d >>> 16;
                                    iArr2[i3] = iArr2[i3] + me4Var.c;
                                }
                            }
                            while (i < 8) {
                                int i4 = (i << 16) | 2;
                                if (iArr2[i] > ((!ne4Var.j || ws3.d()) ? TLObject.FLAG_20 : 262144)) {
                                    ConnectionsManager.getInstance(ne4Var.R).discardConnection(ne4Var.u0 ? ne4Var.y0 : ne4Var.T, i4);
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
