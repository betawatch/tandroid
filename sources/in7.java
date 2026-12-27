// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class in7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;

    public /* synthetic */ in7(wp7 wp7Var, byte b) {
        this.a = b;
        this.b = wp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.u3();
                break;
            case 1:
                wp7Var.getNotificationCenter().k(2, 64);
                break;
            case 2:
                wp7Var.u3();
                break;
            case 3:
                TLRPC.Dialog dialog = wp7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat O0 = wp7Var.O0(Long.valueOf(-j));
                        if (xg2.r0(O0) || O0.restricted) {
                            wp7Var.x4(wp7Var.v2);
                        }
                    } else {
                        wp7Var.x4(dialog);
                    }
                    wp7Var.v2 = null;
                    wp7Var.o5(null);
                    wp7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 4:
                wp7Var.getMessagesStorage().y1(false);
                an.h3(new in7(wp7Var, (byte) 12));
                break;
            case 5:
                wp7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                wp7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                wp7Var.G(true);
                break;
            case 8:
                wp7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 9:
                wp7Var.c2 = false;
                break;
            case 10:
                wp7Var.L(true);
                break;
            case 11:
                wp7Var.c2 = false;
                break;
            case 12:
                wp7Var.getMessagesController().o5(null);
                wp7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 13:
                wp7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 14:
                wp7Var.getNotificationCenter().k(2, 4);
                break;
            case 15:
                wp7Var.N1.clear();
                wp7Var.O1.b();
                wp7Var.P1.clear();
                wp7Var.Q1.clear();
                wp7Var.a1.clear();
                wp7Var.b1.clear();
                wp7Var.c1.clear();
                wp7Var.X0.b();
                wp7Var.Y0.b();
                wp7Var.d1 = 0L;
                wp7Var.e1 = 0L;
                wp7Var.f1 = 0L;
                wp7Var.q0.clear();
                wp7Var.r0.clear();
                wp7Var.d2 = false;
                wp7Var.k2 = null;
                wp7Var.l2 = null;
                break;
            case 16:
                lk4.b("cleanup: isUpdating = false");
                wp7Var.getConnectionsManager().setIsUpdating(false);
                wp7Var.S0.b();
                wp7Var.T0.clear();
                wp7Var.V0.b();
                wp7Var.U0.clear();
                wp7Var.v0.clear();
                wp7Var.w0.b();
                wp7Var.x0.clear();
                wp7Var.y0.b();
                break;
            case 17:
                wp7Var.getNotificationCenter().k(q28.T2, new Object[0]);
                wp7Var.getNotificationCenter().k(q28.P2, new Object[0]);
                wp7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 18:
                wp7Var.B4();
                break;
            case 19:
                wp7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                wp7Var.D4 = Math.max(0, wp7Var.D4 - 1);
                wp7Var.E4++;
                break;
        }
    }
}
