// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class od6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb8 b;

    public /* synthetic */ od6(rb8 rb8Var, byte b) {
        this.a = b;
        this.b = rb8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rb8 rb8Var = this.b;
        switch (b) {
            case 0:
                rb8Var.a();
                break;
            case 1:
                if (rb8Var.P != null && !rb8Var.V) {
                    ul.r(rb8Var.W);
                    rb8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = rb8Var.P;
                    ConnectionsManager.getInstance(rb8Var.O).sendRequestTyped(getgroupcallstars, new sc((byte) 0), new lg2(rb8Var, getgroupcallstars, (byte) 27));
                    break;
                }
                break;
            case 2:
                ul.r(rb8Var.e0);
                z31 z31Var = rb8Var.a0;
                if (z31Var != null) {
                    z31Var.b();
                    rb8Var.a0 = null;
                }
                long j = rb8Var.S;
                if (j <= 0) {
                    rb8Var.i();
                    break;
                } else {
                    rb8Var.S = 0L;
                    rb8Var.T = true;
                    rb8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                rb8Var.e.O(true);
                rb8Var.n.O(true);
                break;
        }
    }
}
