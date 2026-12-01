// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ec6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l98 b;

    public /* synthetic */ ec6(l98 l98Var, byte b) {
        this.a = b;
        this.b = l98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l98 l98Var = this.b;
        switch (b) {
            case 0:
                l98Var.a();
                break;
            case 1:
                if (l98Var.P != null && !l98Var.V) {
                    gl.r(l98Var.W);
                    l98Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = l98Var.P;
                    ConnectionsManager.getInstance(l98Var.O).sendRequestTyped(getgroupcallstars, new hc((byte) 0), new tf2(l98Var, getgroupcallstars, (byte) 27));
                    break;
                }
                break;
            case 2:
                gl.r(l98Var.e0);
                h31 h31Var = l98Var.a0;
                if (h31Var != null) {
                    h31Var.b();
                    l98Var.a0 = null;
                }
                long j = l98Var.S;
                if (j <= 0) {
                    l98Var.i();
                    break;
                } else {
                    l98Var.S = 0L;
                    l98Var.T = true;
                    l98Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                l98Var.e.O(true);
                l98Var.n.O(true);
                break;
        }
    }
}
