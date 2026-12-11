// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class br2 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er2 b;

    public /* synthetic */ br2(er2 er2Var, byte b) {
        this.a = b;
        this.b = er2Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        er2 er2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                er2Var.q.dismiss();
                er2Var.q = null;
                er2Var.r = 0;
                if (tL_error == null) {
                    dr2 dr2Var = er2Var.h;
                    if (dr2Var != null) {
                        dr2Var.close();
                        break;
                    }
                } else {
                    er2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                er2Var.m = false;
                if (peerLinkRequests != null) {
                    er2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    er2Var.k = str;
                    er2Var.l = peerLinkRequests.total_count;
                    er2Var.n = str == null;
                    er2Var.a();
                    dr2 dr2Var2 = er2Var.h;
                    if (dr2Var2 != null) {
                        dr2Var2.Z();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    er2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
