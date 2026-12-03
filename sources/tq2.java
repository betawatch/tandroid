// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq2 b;

    public /* synthetic */ tq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wq2 wq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wq2Var.q.dismiss();
                wq2Var.q = null;
                wq2Var.r = 0;
                if (tL_error == null) {
                    vq2 vq2Var = wq2Var.h;
                    if (vq2Var != null) {
                        vq2Var.close();
                        break;
                    }
                } else {
                    wq2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                wq2Var.m = false;
                if (peerLinkRequests != null) {
                    wq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    wq2Var.k = str;
                    wq2Var.l = peerLinkRequests.total_count;
                    wq2Var.n = str == null;
                    wq2Var.a();
                    vq2 vq2Var2 = wq2Var.h;
                    if (vq2Var2 != null) {
                        vq2Var2.U();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    wq2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
