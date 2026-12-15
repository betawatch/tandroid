// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class of6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd8 b;

    public /* synthetic */ of6(pd8 pd8Var, byte b) {
        this.a = b;
        this.b = pd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd8 pd8Var = this.b;
        switch (b) {
            case 0:
                pd8Var.a();
                break;
            case 1:
                if (pd8Var.P != null && !pd8Var.V) {
                    bm.r(pd8Var.W);
                    pd8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = pd8Var.P;
                    ConnectionsManager.getInstance(pd8Var.O).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new xg2(pd8Var, getgroupcallstars, (byte) 26));
                    break;
                }
                break;
            case 2:
                bm.r(pd8Var.e0);
                e41 e41Var = pd8Var.a0;
                if (e41Var != null) {
                    e41Var.b();
                    pd8Var.a0 = null;
                }
                long j = pd8Var.S;
                if (j <= 0) {
                    pd8Var.i();
                    break;
                } else {
                    pd8Var.S = 0L;
                    pd8Var.T = true;
                    pd8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                pd8Var.e.O(true);
                pd8Var.n.O(true);
                break;
        }
    }
}
