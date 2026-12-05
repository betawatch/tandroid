// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uq2(nt7 nt7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = nt7Var;
        this.b = z;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        boolean z = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                wq2 wq2Var = (wq2) obj;
                wq2Var.i = null;
                wq2Var.g.l(j);
                for (int size = wq2Var.j.size() - 1; size >= 0; size--) {
                    if (uh3.n(((TL_communities.CommunityPeerRequest) wq2Var.j.get(size)).peer) == j) {
                        wq2Var.j.remove(size);
                    }
                }
                wq2Var.a();
                vq2 vq2Var = wq2Var.h;
                if (vq2Var != null) {
                    vq2Var.S();
                }
                kh7 s1 = kh7.s1(wq2Var.d);
                long j2 = wq2Var.e;
                tq2 tq2Var = new tq2(wq2Var, b2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new qc(b3), new az4((Object) s1, j2, (Object) tq2Var, (byte) 3));
                break;
            case 1:
                HashSet hashSet = ((qv7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 2:
                k7b k7bVar = (k7b) obj;
                k7bVar.v1 = j;
                k7bVar.u1 = j;
                if (z) {
                    yd6 yd6Var = k7bVar.w1;
                    yd6Var.c = j;
                    k7bVar.x1.set(yd6Var);
                }
                k7bVar.C0();
                k7bVar.z1.a(true, true);
                j7b j7bVar = k7bVar.t1;
                if (j7bVar != null) {
                    j7bVar.setMyPrivacy(k7bVar.u1);
                    break;
                }
                break;
            case 3:
                ahb ahbVar = (ahb) obj;
                fhb fhbVar = ahbVar.a0;
                if (z) {
                    int i = fhb.T1;
                    kh7.s1(fhbVar.a).c3(Long.valueOf(j), new g14(ahbVar, j, b2), rt7.d3);
                    break;
                } else {
                    int i2 = fhb.T1;
                    kh7.s1(fhbVar.a).e3(0, j, true);
                    break;
                }
            default:
                e6c e6cVar = (e6c) obj;
                e6cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                e6cVar.a.l(j);
                e6cVar.b.l(j);
                e6cVar.d.delete(j);
                e6cVar.s.l(j);
                TLRPC.Chat M0 = e6cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    e6cVar.n(0, j, z);
                }
                e6cVar.y(j, true);
                break;
        }
    }

    public /* synthetic */ uq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
