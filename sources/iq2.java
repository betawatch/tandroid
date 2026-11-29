// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq2 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq2 b;

    public /* synthetic */ iq2(lq2 lq2Var, byte b) {
        this.a = b;
        this.b = lq2Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lq2 lq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                lq2Var.q.dismiss();
                lq2Var.q = null;
                lq2Var.r = 0;
                if (tL_error == null) {
                    kq2 kq2Var = lq2Var.h;
                    if (kq2Var != null) {
                        kq2Var.close();
                        break;
                    }
                } else {
                    lq2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                lq2Var.m = false;
                if (peerLinkRequests != null) {
                    lq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    lq2Var.k = str;
                    lq2Var.l = peerLinkRequests.total_count;
                    lq2Var.n = str == null;
                    lq2Var.a();
                    kq2 kq2Var2 = lq2Var.h;
                    if (kq2Var2 != null) {
                        kq2Var2.V();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    lq2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
