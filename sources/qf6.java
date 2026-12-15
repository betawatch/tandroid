// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd8 b;

    public /* synthetic */ qf6(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.a();
                break;
            case 1:
                if (sd8Var.P != null && !sd8Var.V) {
                    bm.r(sd8Var.W);
                    sd8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = sd8Var.P;
                    ConnectionsManager.getInstance(sd8Var.O).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new xg2(sd8Var, getgroupcallstars, (byte) 26));
                    break;
                }
                break;
            case 2:
                bm.r(sd8Var.e0);
                e41 e41Var = sd8Var.a0;
                if (e41Var != null) {
                    e41Var.b();
                    sd8Var.a0 = null;
                }
                long j = sd8Var.S;
                if (j <= 0) {
                    sd8Var.i();
                    break;
                } else {
                    sd8Var.S = 0L;
                    sd8Var.T = true;
                    sd8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                sd8Var.e.O(true);
                sd8Var.n.O(true);
                break;
        }
    }
}
