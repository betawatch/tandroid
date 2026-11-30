// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp2 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp2 b;

    public /* synthetic */ mp2(pp2 pp2Var, byte b) {
        this.a = b;
        this.b = pp2Var;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pp2 pp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pp2Var.q.dismiss();
                pp2Var.q = null;
                pp2Var.r = 0;
                if (tL_error == null) {
                    op2 op2Var = pp2Var.h;
                    if (op2Var != null) {
                        op2Var.close();
                        break;
                    }
                } else {
                    pp2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                pp2Var.m = false;
                if (peerLinkRequests != null) {
                    pp2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    pp2Var.k = str;
                    pp2Var.l = peerLinkRequests.total_count;
                    pp2Var.n = str == null;
                    pp2Var.a();
                    op2 op2Var2 = pp2Var.h;
                    if (op2Var2 != null) {
                        op2Var2.V();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    pp2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
