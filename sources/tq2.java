// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tq2(zr7 zr7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = zr7Var;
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
                vq2 vq2Var = (vq2) obj;
                vq2Var.i = null;
                vq2Var.g.l(j);
                for (int size = vq2Var.j.size() - 1; size >= 0; size--) {
                    if (uh3.n(((TL_communities.CommunityPeerRequest) vq2Var.j.get(size)).peer) == j) {
                        vq2Var.j.remove(size);
                    }
                }
                vq2Var.a();
                uq2 uq2Var = vq2Var.h;
                if (uq2Var != null) {
                    uq2Var.U();
                }
                yg7 s1 = yg7.s1(vq2Var.d);
                long j2 = vq2Var.e;
                sq2 sq2Var = new sq2(vq2Var, b2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new pc(b3), new qy4((Object) s1, j2, (Object) sq2Var, (byte) 3));
                break;
            case 1:
                HashSet hashSet = ((eu7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 2:
                v5b v5bVar = (v5b) obj;
                v5bVar.v1 = j;
                v5bVar.u1 = j;
                if (z) {
                    md6 md6Var = v5bVar.w1;
                    md6Var.c = j;
                    v5bVar.x1.set(md6Var);
                }
                v5bVar.C0();
                v5bVar.z1.a(true, true);
                u5b u5bVar = v5bVar.t1;
                if (u5bVar != null) {
                    u5bVar.setMyPrivacy(v5bVar.u1);
                    break;
                }
                break;
            case 3:
                mfb mfbVar = (mfb) obj;
                rfb rfbVar = mfbVar.a0;
                if (z) {
                    int i = rfb.T1;
                    yg7.s1(rfbVar.a).b3(Long.valueOf(j), new f14(mfbVar, j, b2), ds7.d3);
                    break;
                } else {
                    int i2 = rfb.T1;
                    yg7.s1(rfbVar.a).d3(0, j, true);
                    break;
                }
            default:
                p4c p4cVar = (p4c) obj;
                p4cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                p4cVar.a.l(j);
                p4cVar.b.l(j);
                p4cVar.d.delete(j);
                p4cVar.s.l(j);
                TLRPC.Chat M0 = p4cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    p4cVar.n(0, j, z);
                }
                p4cVar.y(j, true);
                break;
        }
    }

    public /* synthetic */ tq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
