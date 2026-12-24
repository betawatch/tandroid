// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lr2 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or2 b;

    public /* synthetic */ lr2(or2 or2Var, byte b) {
        this.a = b;
        this.b = or2Var;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        or2 or2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                or2Var.q.dismiss();
                or2Var.q = null;
                or2Var.r = 0;
                if (tL_error == null) {
                    nr2 nr2Var = or2Var.h;
                    if (nr2Var != null) {
                        nr2Var.close();
                        break;
                    }
                } else {
                    or2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                or2Var.m = false;
                if (peerLinkRequests != null) {
                    or2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    or2Var.k = str;
                    or2Var.l = peerLinkRequests.total_count;
                    or2Var.n = str == null;
                    or2Var.a();
                    nr2 nr2Var2 = or2Var.h;
                    if (nr2Var2 != null) {
                        nr2Var2.C();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    or2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
