// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp2 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op2 b;

    public /* synthetic */ lp2(op2 op2Var, byte b) {
        this.a = b;
        this.b = op2Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                op2Var.q.dismiss();
                op2Var.q = null;
                op2Var.r = 0;
                if (tL_error == null) {
                    np2 np2Var = op2Var.h;
                    if (np2Var != null) {
                        np2Var.close();
                        break;
                    }
                } else {
                    op2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                op2Var.m = false;
                if (peerLinkRequests != null) {
                    op2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    op2Var.k = str;
                    op2Var.l = peerLinkRequests.total_count;
                    op2Var.n = str == null;
                    op2Var.a();
                    np2 np2Var2 = op2Var.h;
                    if (np2Var2 != null) {
                        np2Var2.W();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    op2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
