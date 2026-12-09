// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr2 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr2 b;

    public /* synthetic */ cr2(fr2 fr2Var, byte b) {
        this.a = b;
        this.b = fr2Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fr2 fr2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fr2Var.q.dismiss();
                fr2Var.q = null;
                fr2Var.r = 0;
                if (tL_error == null) {
                    er2 er2Var = fr2Var.h;
                    if (er2Var != null) {
                        er2Var.close();
                        break;
                    }
                } else {
                    fr2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                fr2Var.m = false;
                if (peerLinkRequests != null) {
                    fr2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    fr2Var.k = str;
                    fr2Var.l = peerLinkRequests.total_count;
                    fr2Var.n = str == null;
                    fr2Var.a();
                    er2 er2Var2 = fr2Var.h;
                    if (er2Var2 != null) {
                        er2Var2.b0();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    fr2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
