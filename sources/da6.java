// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class da6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a78 b;

    public /* synthetic */ da6(a78 a78Var, byte b) {
        this.a = b;
        this.b = a78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a78 a78Var = this.b;
        switch (b) {
            case 0:
                a78Var.a();
                break;
            case 1:
                if (a78Var.P != null && !a78Var.V) {
                    gl.r(a78Var.W);
                    a78Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = a78Var.P;
                    ConnectionsManager.getInstance(a78Var.O).sendRequestTyped(getgroupcallstars, new hc((byte) 0), new ze2(a78Var, getgroupcallstars, (byte) 27));
                    break;
                }
                break;
            case 2:
                gl.r(a78Var.e0);
                w21 w21Var = a78Var.a0;
                if (w21Var != null) {
                    w21Var.b();
                    a78Var.a0 = null;
                }
                long j = a78Var.S;
                if (j <= 0) {
                    a78Var.i();
                    break;
                } else {
                    a78Var.S = 0L;
                    a78Var.T = true;
                    a78Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                a78Var.e.O(true);
                a78Var.n.O(true);
                break;
        }
    }
}
