// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;

    public /* synthetic */ pm7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.getNotificationCenter().k(2, 64);
                break;
            case 1:
                TLRPC.Dialog dialog = ep7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = ep7Var.M0(Long.valueOf(-j));
                        if (dg2.r0(M0) || M0.restricted) {
                            ep7Var.r4(ep7Var.v2);
                        }
                    } else {
                        ep7Var.r4(dialog);
                    }
                    ep7Var.v2 = null;
                    ep7Var.i5(null);
                    ep7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 2:
                ep7Var.p3();
                break;
            case 3:
                ep7Var.getMessagesStorage().x1(false);
                cm.f3(new pm7(ep7Var, (byte) 11));
                break;
            case 4:
                ep7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 5:
                ep7Var.G(true);
                break;
            case 6:
                ep7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                ep7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                ep7Var.c2 = false;
                break;
            case 9:
                ep7Var.L(true);
                break;
            case 10:
                ep7Var.c2 = false;
                break;
            case 11:
                ep7Var.getMessagesController().i5(null);
                ep7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 12:
                ep7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 13:
                ep7Var.getNotificationCenter().k(2, 4);
                break;
            case 14:
                ep7Var.N1.clear();
                ep7Var.O1.b();
                ep7Var.P1.clear();
                ep7Var.Q1.clear();
                ep7Var.a1.clear();
                ep7Var.b1.clear();
                ep7Var.c1.clear();
                ep7Var.X0.b();
                ep7Var.Y0.b();
                ep7Var.d1 = 0L;
                ep7Var.e1 = 0L;
                ep7Var.f1 = 0L;
                ep7Var.q0.clear();
                ep7Var.r0.clear();
                ep7Var.d2 = false;
                ep7Var.k2 = null;
                ep7Var.l2 = null;
                break;
            case 15:
                pj4.b("cleanup: isUpdating = false");
                ep7Var.getConnectionsManager().setIsUpdating(false);
                ep7Var.S0.b();
                ep7Var.T0.clear();
                ep7Var.V0.b();
                ep7Var.U0.clear();
                ep7Var.v0.clear();
                ep7Var.w0.b();
                ep7Var.x0.clear();
                ep7Var.y0.b();
                break;
            case 16:
                ep7Var.getNotificationCenter().k(v18.T2, new Object[0]);
                ep7Var.getNotificationCenter().k(v18.P2, new Object[0]);
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 17:
                ep7Var.v4();
                break;
            case 18:
                ep7Var.getNotificationCenter().k(2, 4);
                break;
            case 19:
                ep7Var.h2 = false;
                break;
            default:
                ep7Var.C4 = Math.max(0, ep7Var.C4 - 1);
                ep7Var.D4++;
                break;
        }
    }
}
