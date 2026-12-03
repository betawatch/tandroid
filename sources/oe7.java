// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;

    public /* synthetic */ oe7(ah7 ah7Var, byte b) {
        this.a = b;
        this.b = ah7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.p3();
                break;
            case 1:
                TLRPC.Dialog dialog = ah7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = ah7Var.M0(Long.valueOf(-j));
                        if (oe2.r0(M0) || M0.restricted) {
                            ah7Var.r4(ah7Var.s2);
                        }
                    } else {
                        ah7Var.r4(dialog);
                    }
                    ah7Var.s2 = null;
                    ah7Var.i5(null);
                    ah7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 2:
                ah7Var.p3();
                break;
            case 3:
                ah7Var.getMessagesStorage().v1(false);
                pl.e3(new oe7(ah7Var, (byte) 11));
                break;
            case 4:
                ah7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 5:
                ah7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                ah7Var.Z1 = false;
                break;
            case 7:
                ah7Var.G(true);
                break;
            case 8:
                ah7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 9:
                ah7Var.Z1 = false;
                break;
            case 10:
                ah7Var.L(true);
                break;
            case 11:
                ah7Var.getMessagesController().i5(null);
                ah7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 12:
                ah7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 13:
                ah7Var.getNotificationCenter().k(2, 4);
                break;
            case 14:
                ah7Var.K1.clear();
                ah7Var.L1.b();
                ah7Var.M1.clear();
                ah7Var.N1.clear();
                ah7Var.X0.clear();
                ah7Var.Y0.clear();
                ah7Var.Z0.clear();
                ah7Var.U0.b();
                ah7Var.V0.b();
                ah7Var.a1 = 0L;
                ah7Var.b1 = 0L;
                ah7Var.c1 = 0L;
                ah7Var.n0.clear();
                ah7Var.o0.clear();
                ah7Var.a2 = false;
                ah7Var.h2 = null;
                ah7Var.i2 = null;
                break;
            case 15:
                ve4.b("cleanup: isUpdating = false");
                ah7Var.getConnectionsManager().setIsUpdating(false);
                ah7Var.P0.b();
                ah7Var.Q0.clear();
                ah7Var.S0.b();
                ah7Var.R0.clear();
                ah7Var.s0.clear();
                ah7Var.t0.b();
                ah7Var.u0.clear();
                ah7Var.v0.b();
                break;
            case 16:
                ah7Var.getNotificationCenter().k(es7.R2, new Object[0]);
                ah7Var.getNotificationCenter().k(es7.N2, new Object[0]);
                ah7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 17:
                ah7Var.v4();
                break;
            case 18:
                ah7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                ah7Var.e2 = false;
                break;
        }
    }
}
