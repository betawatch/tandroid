// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq2 b;

    public /* synthetic */ sq2(vq2 vq2Var, byte b) {
        this.a = b;
        this.b = vq2Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vq2 vq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                vq2Var.q.dismiss();
                vq2Var.q = null;
                vq2Var.r = 0;
                if (tL_error == null) {
                    uq2 uq2Var = vq2Var.h;
                    if (uq2Var != null) {
                        uq2Var.close();
                        break;
                    }
                } else {
                    vq2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                vq2Var.m = false;
                if (peerLinkRequests != null) {
                    vq2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    vq2Var.k = str;
                    vq2Var.l = peerLinkRequests.total_count;
                    vq2Var.n = str == null;
                    vq2Var.a();
                    uq2 uq2Var2 = vq2Var.h;
                    if (uq2Var2 != null) {
                        uq2Var2.U();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    vq2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
