// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ug7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;

    public /* synthetic */ ug7(ij7 ij7Var, byte b) {
        this.a = b;
        this.b = ij7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.getNotificationCenter().k(2, 64);
                break;
            case 1:
                TLRPC.Dialog dialog = ij7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = ij7Var.M0(Long.valueOf(-j));
                        if (bf2.r0(M0) || M0.restricted) {
                            ij7Var.r4(ij7Var.s2);
                        }
                    } else {
                        ij7Var.r4(dialog);
                    }
                    ij7Var.s2 = null;
                    ij7Var.i5(null);
                    ij7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 2:
                ij7Var.p3();
                break;
            case 3:
                ij7Var.getMessagesStorage().w1(false);
                bm.f3(new ug7(ij7Var, (byte) 11));
                break;
            case 4:
                ij7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 5:
                ij7Var.G(true);
                break;
            case 6:
                ij7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                ij7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                ij7Var.Z1 = false;
                break;
            case 9:
                ij7Var.L(true);
                break;
            case 10:
                ij7Var.Z1 = false;
                break;
            case 11:
                ij7Var.getMessagesController().i5(null);
                ij7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 12:
                ij7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 13:
                ij7Var.getNotificationCenter().k(2, 4);
                break;
            case 14:
                ij7Var.K1.clear();
                ij7Var.L1.b();
                ij7Var.M1.clear();
                ij7Var.N1.clear();
                ij7Var.X0.clear();
                ij7Var.Y0.clear();
                ij7Var.Z0.clear();
                ij7Var.U0.b();
                ij7Var.V0.b();
                ij7Var.a1 = 0L;
                ij7Var.b1 = 0L;
                ij7Var.c1 = 0L;
                ij7Var.n0.clear();
                ij7Var.o0.clear();
                ij7Var.a2 = false;
                ij7Var.h2 = null;
                ij7Var.i2 = null;
                break;
            case 15:
                zf4.b("cleanup: isUpdating = false");
                ij7Var.getConnectionsManager().setIsUpdating(false);
                ij7Var.P0.b();
                ij7Var.Q0.clear();
                ij7Var.S0.b();
                ij7Var.R0.clear();
                ij7Var.s0.clear();
                ij7Var.t0.b();
                ij7Var.u0.clear();
                ij7Var.v0.b();
                break;
            case 16:
                ij7Var.getNotificationCenter().k(ov7.T2, new Object[0]);
                ij7Var.getNotificationCenter().k(ov7.P2, new Object[0]);
                ij7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 17:
                ij7Var.v4();
                break;
            case 18:
                ij7Var.getNotificationCenter().k(2, 4);
                break;
            case 19:
                ij7Var.e2 = false;
                break;
            default:
                ij7Var.z4 = Math.max(0, ij7Var.z4 - 1);
                ij7Var.A4++;
                break;
        }
    }
}
