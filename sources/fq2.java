// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq2 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq2 b;

    public /* synthetic */ fq2(iq2 iq2Var, byte b) {
        this.a = b;
        this.b = iq2Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                iq2Var.q.dismiss();
                iq2Var.q = null;
                iq2Var.r = 0;
                if (tL_error == null) {
                    hq2 hq2Var = iq2Var.h;
                    if (hq2Var != null) {
                        hq2Var.close();
                        break;
                    }
                } else {
                    iq2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                iq2Var.m = false;
                if (peerLinkRequests != null) {
                    iq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    iq2Var.k = str;
                    iq2Var.l = peerLinkRequests.total_count;
                    iq2Var.n = str == null;
                    iq2Var.a();
                    hq2 hq2Var2 = iq2Var.h;
                    if (hq2Var2 != null) {
                        hq2Var2.e();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    iq2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
