// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ad6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba8 b;

    public /* synthetic */ ad6(ba8 ba8Var, byte b) {
        this.a = b;
        this.b = ba8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ba8 ba8Var = this.b;
        switch (b) {
            case 0:
                ba8Var.a();
                break;
            case 1:
                if (ba8Var.P != null && !ba8Var.V) {
                    pl.r(ba8Var.W);
                    ba8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = ba8Var.P;
                    ConnectionsManager.getInstance(ba8Var.O).sendRequestTyped(getgroupcallstars, new qc((byte) 0), new hg2(ba8Var, getgroupcallstars, (byte) 27));
                    break;
                }
                break;
            case 2:
                pl.r(ba8Var.e0);
                u31 u31Var = ba8Var.a0;
                if (u31Var != null) {
                    u31Var.b();
                    ba8Var.a0 = null;
                }
                long j = ba8Var.S;
                if (j <= 0) {
                    ba8Var.i();
                    break;
                } else {
                    ba8Var.S = 0L;
                    ba8Var.T = true;
                    ba8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                ba8Var.e.O(true);
                ba8Var.n.O(true);
                break;
        }
    }
}
