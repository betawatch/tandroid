// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class on7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;

    public /* synthetic */ on7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.u3();
                break;
            case 1:
                cq7Var.getNotificationCenter().k(2, 64);
                break;
            case 2:
                cq7Var.u3();
                break;
            case 3:
                TLRPC.Dialog dialog = cq7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(-j));
                        if (fh2.r0(O0) || O0.restricted) {
                            cq7Var.w4(cq7Var.v2);
                        }
                    } else {
                        cq7Var.w4(dialog);
                    }
                    cq7Var.v2 = null;
                    cq7Var.n5(null);
                    cq7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 4:
                cq7Var.getMessagesStorage().x1(false);
                cn.g3(new on7(cq7Var, (byte) 12));
                break;
            case 5:
                cq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                cq7Var.G(true);
                break;
            case 7:
                cq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                cq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 9:
                cq7Var.c2 = false;
                break;
            case 10:
                cq7Var.L(true);
                break;
            case 11:
                cq7Var.c2 = false;
                break;
            case 12:
                cq7Var.getMessagesController().n5(null);
                cq7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 13:
                cq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 14:
                cq7Var.getNotificationCenter().k(2, 4);
                break;
            case 15:
                cq7Var.N1.clear();
                cq7Var.O1.b();
                cq7Var.P1.clear();
                cq7Var.Q1.clear();
                cq7Var.a1.clear();
                cq7Var.b1.clear();
                cq7Var.c1.clear();
                cq7Var.X0.b();
                cq7Var.Y0.b();
                cq7Var.d1 = 0L;
                cq7Var.e1 = 0L;
                cq7Var.f1 = 0L;
                cq7Var.q0.clear();
                cq7Var.r0.clear();
                cq7Var.d2 = false;
                cq7Var.k2 = null;
                cq7Var.l2 = null;
                break;
            case 16:
                rk4.b("cleanup: isUpdating = false");
                cq7Var.getConnectionsManager().setIsUpdating(false);
                cq7Var.S0.b();
                cq7Var.T0.clear();
                cq7Var.V0.b();
                cq7Var.U0.clear();
                cq7Var.v0.clear();
                cq7Var.w0.b();
                cq7Var.x0.clear();
                cq7Var.y0.b();
                break;
            case 17:
                cq7Var.getNotificationCenter().k(v28.T2, new Object[0]);
                cq7Var.getNotificationCenter().k(v28.P2, new Object[0]);
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 18:
                cq7Var.A4();
                break;
            case 19:
                cq7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                cq7Var.D4 = Math.max(0, cq7Var.D4 - 1);
                cq7Var.E4++;
                break;
        }
    }
}
