// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class se7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;

    public /* synthetic */ se7(yg7 yg7Var, byte b) {
        this.a = b;
        this.b = yg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.o3();
                break;
            case 1:
                yg7Var.o3();
                break;
            case 2:
                yg7Var.getMessagesStorage().u1(false);
                ol.d3(new se7(yg7Var, (byte) 10));
                break;
            case 3:
                yg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 4:
                yg7Var.X1 = false;
                break;
            case 5:
                yg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 6:
                yg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 7:
                yg7Var.G(true);
                break;
            case 8:
                yg7Var.X1 = false;
                break;
            case 9:
                yg7Var.L(true);
                break;
            case 10:
                yg7Var.getMessagesController().g5(null);
                yg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                break;
            case 11:
                yg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 12:
                yg7Var.getNotificationCenter().k(2, 4);
                break;
            case 13:
                yg7Var.I1.clear();
                yg7Var.J1.b();
                yg7Var.K1.clear();
                yg7Var.L1.clear();
                yg7Var.V0.clear();
                yg7Var.W0.clear();
                yg7Var.X0.clear();
                yg7Var.S0.b();
                yg7Var.T0.b();
                yg7Var.Y0 = 0L;
                yg7Var.Z0 = 0L;
                yg7Var.a1 = 0L;
                yg7Var.l0.clear();
                yg7Var.m0.clear();
                yg7Var.Y1 = false;
                yg7Var.f2 = null;
                yg7Var.g2 = null;
                break;
            case 14:
                ue4.b("cleanup: isUpdating = false");
                yg7Var.getConnectionsManager().setIsUpdating(false);
                yg7Var.N0.b();
                yg7Var.O0.clear();
                yg7Var.Q0.b();
                yg7Var.P0.clear();
                yg7Var.q0.clear();
                yg7Var.r0.b();
                yg7Var.s0.clear();
                yg7Var.t0.b();
                break;
            case 15:
                yg7Var.getNotificationCenter().k(ds7.R2, new Object[0]);
                yg7Var.getNotificationCenter().k(ds7.N2, new Object[0]);
                yg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 16:
                yg7Var.t4();
                break;
            case 17:
                yg7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                yg7Var.c2 = false;
                break;
        }
    }
}
