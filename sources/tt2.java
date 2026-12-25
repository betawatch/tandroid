// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tt2 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt2 b;

    public /* synthetic */ tt2(wt2 wt2Var, byte b) {
        this.a = b;
        this.b = wt2Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wt2Var.q.dismiss();
                wt2Var.q = null;
                wt2Var.r = 0;
                if (tL_error == null) {
                    vt2 vt2Var = wt2Var.h;
                    if (vt2Var != null) {
                        vt2Var.close();
                        break;
                    }
                } else {
                    wt2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                wt2Var.m = false;
                if (peerLinkRequests != null) {
                    wt2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    wt2Var.k = str;
                    wt2Var.l = peerLinkRequests.total_count;
                    wt2Var.n = str == null;
                    wt2Var.a();
                    vt2 vt2Var2 = wt2Var.h;
                    if (vt2Var2 != null) {
                        vt2Var2.y();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    wt2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
