// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss2 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vs2 b;

    public /* synthetic */ ss2(vs2 vs2Var, byte b) {
        this.a = b;
        this.b = vs2Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vs2 vs2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                vs2Var.q.dismiss();
                vs2Var.q = null;
                vs2Var.r = 0;
                if (tL_error == null) {
                    us2 us2Var = vs2Var.h;
                    if (us2Var != null) {
                        us2Var.close();
                        break;
                    }
                } else {
                    vs2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                vs2Var.m = false;
                if (peerLinkRequests != null) {
                    vs2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    vs2Var.k = str;
                    vs2Var.l = peerLinkRequests.total_count;
                    vs2Var.n = str == null;
                    vs2Var.a();
                    us2 us2Var2 = vs2Var.h;
                    if (us2Var2 != null) {
                        us2Var2.y();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    vs2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
