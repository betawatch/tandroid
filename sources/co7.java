// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class co7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;

    public /* synthetic */ co7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.t3();
                break;
            case 1:
                pq7Var.getNotificationCenter().k(2, 64);
                break;
            case 2:
                pq7Var.t3();
                break;
            case 3:
                TLRPC.Dialog dialog = pq7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(-j));
                        if (hh2.r0(N0) || N0.restricted) {
                            pq7Var.v4(pq7Var.v2);
                        }
                    } else {
                        pq7Var.v4(dialog);
                    }
                    pq7Var.v2 = null;
                    pq7Var.m5(null);
                    pq7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 4:
                pq7Var.getMessagesStorage().x1(false);
                cn.g3(new co7(pq7Var, (byte) 12));
                break;
            case 5:
                pq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                pq7Var.G(true);
                break;
            case 7:
                pq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                pq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 9:
                pq7Var.c2 = false;
                break;
            case 10:
                pq7Var.L(true);
                break;
            case 11:
                pq7Var.c2 = false;
                break;
            case 12:
                pq7Var.getMessagesController().m5(null);
                pq7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 13:
                pq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 14:
                pq7Var.getNotificationCenter().k(2, 4);
                break;
            case 15:
                pq7Var.N1.clear();
                pq7Var.O1.b();
                pq7Var.P1.clear();
                pq7Var.Q1.clear();
                pq7Var.a1.clear();
                pq7Var.b1.clear();
                pq7Var.c1.clear();
                pq7Var.X0.b();
                pq7Var.Y0.b();
                pq7Var.d1 = 0L;
                pq7Var.e1 = 0L;
                pq7Var.f1 = 0L;
                pq7Var.q0.clear();
                pq7Var.r0.clear();
                pq7Var.d2 = false;
                pq7Var.k2 = null;
                pq7Var.l2 = null;
                break;
            case 16:
                tk4.b("cleanup: isUpdating = false");
                pq7Var.getConnectionsManager().setIsUpdating(false);
                pq7Var.S0.b();
                pq7Var.T0.clear();
                pq7Var.V0.b();
                pq7Var.U0.clear();
                pq7Var.v0.clear();
                pq7Var.w0.b();
                pq7Var.x0.clear();
                pq7Var.y0.b();
                break;
            case 17:
                pq7Var.getNotificationCenter().k(j38.T2, new Object[0]);
                pq7Var.getNotificationCenter().k(j38.P2, new Object[0]);
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 18:
                pq7Var.z4();
                break;
            case 19:
                pq7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                pq7Var.D4 = Math.max(0, pq7Var.D4 - 1);
                pq7Var.E4++;
                break;
        }
    }
}
