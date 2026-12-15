// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd8 b;

    public /* synthetic */ tf6(vd8 vd8Var, byte b) {
        this.a = b;
        this.b = vd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vd8 vd8Var = this.b;
        switch (b) {
            case 0:
                vd8Var.a();
                break;
            case 1:
                if (vd8Var.P != null && !vd8Var.V) {
                    bm.r(vd8Var.W);
                    vd8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = vd8Var.P;
                    ConnectionsManager.getInstance(vd8Var.O).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new xg2(vd8Var, getgroupcallstars, (byte) 26));
                    break;
                }
                break;
            case 2:
                bm.r(vd8Var.e0);
                e41 e41Var = vd8Var.a0;
                if (e41Var != null) {
                    e41Var.b();
                    vd8Var.a0 = null;
                }
                long j = vd8Var.S;
                if (j <= 0) {
                    vd8Var.i();
                    break;
                } else {
                    vd8Var.S = 0L;
                    vd8Var.T = true;
                    vd8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                vd8Var.e.O(true);
                vd8Var.n.O(true);
                break;
        }
    }
}
