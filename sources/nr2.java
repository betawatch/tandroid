// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nr2 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qr2 b;

    public /* synthetic */ nr2(qr2 qr2Var, byte b) {
        this.a = b;
        this.b = qr2Var;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qr2 qr2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qr2Var.q.dismiss();
                qr2Var.q = null;
                qr2Var.r = 0;
                if (tL_error == null) {
                    pr2 pr2Var = qr2Var.h;
                    if (pr2Var != null) {
                        pr2Var.close();
                        break;
                    }
                } else {
                    qr2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                qr2Var.m = false;
                if (peerLinkRequests != null) {
                    qr2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    qr2Var.k = str;
                    qr2Var.l = peerLinkRequests.total_count;
                    qr2Var.n = str == null;
                    qr2Var.a();
                    pr2 pr2Var2 = qr2Var.h;
                    if (pr2Var2 != null) {
                        pr2Var2.Y0();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    qr2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
