// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class je7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;

    public /* synthetic */ je7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.c2 = false;
                break;
            case 1:
                gg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 2:
                gg7Var.G(true);
                break;
            case 3:
                gg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 4:
                gg7Var.c2 = false;
                break;
            case 5:
                gg7Var.L(true);
                break;
            case 6:
                gg7Var.getMessagesController().m5(null);
                gg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 7:
                gg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 8:
                gg7Var.getNotificationCenter().k(2, 4);
                break;
            case 9:
                gg7Var.s3();
                break;
            case 10:
                gg7Var.getNotificationCenter().k(2, 4);
                break;
            case 11:
                gg7Var.N1.clear();
                gg7Var.O1.b();
                gg7Var.P1.clear();
                gg7Var.Q1.clear();
                gg7Var.a1.clear();
                gg7Var.b1.clear();
                gg7Var.c1.clear();
                gg7Var.X0.b();
                gg7Var.Y0.b();
                gg7Var.d1 = 0L;
                gg7Var.e1 = 0L;
                gg7Var.f1 = 0L;
                gg7Var.q0.clear();
                gg7Var.r0.clear();
                gg7Var.d2 = false;
                gg7Var.k2 = null;
                gg7Var.l2 = null;
                break;
            case 12:
                qe4.b("cleanup: isUpdating = false");
                gg7Var.getConnectionsManager().setIsUpdating(false);
                gg7Var.S0.b();
                gg7Var.T0.clear();
                gg7Var.V0.b();
                gg7Var.U0.clear();
                gg7Var.v0.clear();
                gg7Var.w0.b();
                gg7Var.x0.clear();
                gg7Var.y0.b();
                break;
            case 13:
                gg7Var.getNotificationCenter().k(ws7.T2, new Object[0]);
                gg7Var.getNotificationCenter().k(ws7.P2, new Object[0]);
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 14:
                gg7 messagesController = gg7Var.getMessagesController();
                gg7Var.getNotificationCenter().a(messagesController, ws7.W1);
                gg7Var.getNotificationCenter().a(messagesController, ws7.X1);
                gg7Var.getNotificationCenter().a(messagesController, ws7.Y1);
                gg7Var.getNotificationCenter().a(messagesController, ws7.a2);
                gg7Var.getNotificationCenter().a(messagesController, ws7.b2);
                gg7Var.getNotificationCenter().a(messagesController, 21);
                gg7Var.getNotificationCenter().a(messagesController, 51);
                break;
            case 15:
                gg7Var.z4();
                break;
            case 16:
                p71 p71Var = gg7Var.C4;
                if (p71Var != null) {
                    p71Var.a(Boolean.TRUE);
                    gg7Var.C4 = null;
                    break;
                }
                break;
            case 17:
                gg7Var.getNotificationCenter().k(ws7.P2, new Object[0]);
                break;
            case 18:
                p71 p71Var2 = gg7Var.C4;
                if (p71Var2 != null) {
                    p71Var2.a(Boolean.TRUE);
                    gg7Var.C4 = null;
                    break;
                }
                break;
            case 19:
                p71 p71Var3 = gg7Var.C4;
                if (p71Var3 != null) {
                    p71Var3.a(Boolean.FALSE);
                    gg7Var.C4 = null;
                    break;
                }
                break;
            default:
                gg7Var.D4 = Math.max(0, gg7Var.D4 - 1);
                gg7Var.E4++;
                break;
        }
    }
}
