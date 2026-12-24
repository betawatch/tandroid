// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ai7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;

    public /* synthetic */ ai7(pk7 pk7Var, byte b) {
        this.a = b;
        this.b = pk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.r3();
                break;
            case 1:
                pk7Var.getNotificationCenter().k(2, 64);
                break;
            case 2:
                pk7Var.r3();
                break;
            case 3:
                TLRPC.Dialog dialog = pk7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = pk7Var.M0(Long.valueOf(-j));
                        if (bf2.r0(M0) || M0.restricted) {
                            pk7Var.t4(pk7Var.s2);
                        }
                    } else {
                        pk7Var.t4(dialog);
                    }
                    pk7Var.s2 = null;
                    pk7Var.k5(null);
                    pk7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 4:
                pk7Var.getMessagesStorage().x1(false);
                bm.g3(new ai7(pk7Var, (byte) 12));
                break;
            case 5:
                pk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                pk7Var.G(true);
                break;
            case 7:
                pk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                pk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 9:
                pk7Var.Z1 = false;
                break;
            case 10:
                pk7Var.L(true);
                break;
            case 11:
                pk7Var.Z1 = false;
                break;
            case 12:
                pk7Var.getMessagesController().k5(null);
                pk7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 13:
                pk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 14:
                pk7Var.getNotificationCenter().k(2, 4);
                break;
            case 15:
                pk7Var.K1.clear();
                pk7Var.L1.b();
                pk7Var.M1.clear();
                pk7Var.N1.clear();
                pk7Var.X0.clear();
                pk7Var.Y0.clear();
                pk7Var.Z0.clear();
                pk7Var.U0.b();
                pk7Var.V0.b();
                pk7Var.a1 = 0L;
                pk7Var.b1 = 0L;
                pk7Var.c1 = 0L;
                pk7Var.n0.clear();
                pk7Var.o0.clear();
                pk7Var.a2 = false;
                pk7Var.h2 = null;
                pk7Var.i2 = null;
                break;
            case 16:
                zf4.b("cleanup: isUpdating = false");
                pk7Var.getConnectionsManager().setIsUpdating(false);
                pk7Var.P0.b();
                pk7Var.Q0.clear();
                pk7Var.S0.b();
                pk7Var.R0.clear();
                pk7Var.s0.clear();
                pk7Var.t0.b();
                pk7Var.u0.clear();
                pk7Var.v0.b();
                break;
            case 17:
                pk7Var.getNotificationCenter().k(xw7.T2, new Object[0]);
                pk7Var.getNotificationCenter().k(xw7.P2, new Object[0]);
                pk7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 18:
                pk7Var.x4();
                break;
            case 19:
                pk7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                pk7Var.z4 = Math.max(0, pk7Var.z4 - 1);
                pk7Var.A4++;
                break;
        }
    }
}
