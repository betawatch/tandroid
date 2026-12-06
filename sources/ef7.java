// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ef7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;

    public /* synthetic */ ef7(qh7 qh7Var, byte b) {
        this.a = b;
        this.b = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.getNotificationCenter().k(2, 64);
                break;
            case 1:
                TLRPC.Dialog dialog = qh7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = qh7Var.M0(Long.valueOf(-j));
                        if (se2.r0(M0) || M0.restricted) {
                            qh7Var.r4(qh7Var.s2);
                        }
                    } else {
                        qh7Var.r4(dialog);
                    }
                    qh7Var.s2 = null;
                    qh7Var.i5(null);
                    qh7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 2:
                qh7Var.p3();
                break;
            case 3:
                qh7Var.getMessagesStorage().v1(false);
                ul.e3(new ef7(qh7Var, (byte) 11));
                break;
            case 4:
                qh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 5:
                qh7Var.G(true);
                break;
            case 6:
                qh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                qh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                qh7Var.Z1 = false;
                break;
            case 9:
                qh7Var.L(true);
                break;
            case 10:
                qh7Var.Z1 = false;
                break;
            case 11:
                qh7Var.getMessagesController().i5(null);
                qh7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 12:
                qh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 13:
                qh7Var.getNotificationCenter().k(2, 4);
                break;
            case 14:
                qh7Var.K1.clear();
                qh7Var.L1.b();
                qh7Var.M1.clear();
                qh7Var.N1.clear();
                qh7Var.X0.clear();
                qh7Var.Y0.clear();
                qh7Var.Z0.clear();
                qh7Var.U0.b();
                qh7Var.V0.b();
                qh7Var.a1 = 0L;
                qh7Var.b1 = 0L;
                qh7Var.c1 = 0L;
                qh7Var.n0.clear();
                qh7Var.o0.clear();
                qh7Var.a2 = false;
                qh7Var.h2 = null;
                qh7Var.i2 = null;
                break;
            case 15:
                if4.b("cleanup: isUpdating = false");
                qh7Var.getConnectionsManager().setIsUpdating(false);
                qh7Var.P0.b();
                qh7Var.Q0.clear();
                qh7Var.S0.b();
                qh7Var.R0.clear();
                qh7Var.s0.clear();
                qh7Var.t0.b();
                qh7Var.u0.clear();
                qh7Var.v0.b();
                break;
            case 16:
                qh7Var.getNotificationCenter().k(yt7.T2, new Object[0]);
                qh7Var.getNotificationCenter().k(yt7.P2, new Object[0]);
                qh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 17:
                qh7Var.v4();
                break;
            case 18:
                qh7Var.getNotificationCenter().k(2, 4);
                break;
            case 19:
                qh7Var.e2 = false;
                break;
            default:
                qh7Var.z4 = Math.max(0, qh7Var.z4 - 1);
                qh7Var.A4++;
                break;
        }
    }
}
