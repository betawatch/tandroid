// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ np2(hq7 hq7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = hq7Var;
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
                pp2 pp2Var = (pp2) obj;
                pp2Var.i = null;
                pp2Var.g.l(j);
                for (int size = pp2Var.j.size() - 1; size >= 0; size--) {
                    if (ig3.n(((TL_communities.CommunityPeerRequest) pp2Var.j.get(size)).peer) == j) {
                        pp2Var.j.remove(size);
                    }
                }
                pp2Var.a();
                op2 op2Var = pp2Var.h;
                if (op2Var != null) {
                    op2Var.V();
                }
                ef7 s1 = ef7.s1(pp2Var.d);
                long j2 = pp2Var.e;
                mp2 mp2Var = new mp2(pp2Var, b2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new ic(b3), new ax4((Object) s1, j2, (Object) mp2Var, (byte) 3));
                break;
            case 1:
                HashSet hashSet = ((ls7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 2:
                y3b y3bVar = (y3b) obj;
                y3bVar.z1 = j;
                y3bVar.y1 = j;
                if (z) {
                    vb6 vb6Var = y3bVar.A1;
                    vb6Var.c = j;
                    y3bVar.B1.set(vb6Var);
                }
                y3bVar.I0();
                y3bVar.D1.a(true, true);
                x3b x3bVar = y3bVar.x1;
                if (x3bVar != null) {
                    x3bVar.setMyPrivacy(y3bVar.y1);
                    break;
                }
                break;
            case 3:
                pdb pdbVar = (pdb) obj;
                udb udbVar = pdbVar.a0;
                if (z) {
                    int i = udb.X1;
                    ef7.s1(udbVar.a).c3(Long.valueOf(j), new oz3(pdbVar, j, b2), lq7.d3);
                    break;
                } else {
                    int i2 = udb.X1;
                    ef7.s1(udbVar.a).e3(0, j, true);
                    break;
                }
            default:
                p2c p2cVar = (p2c) obj;
                p2cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                p2cVar.a.l(j);
                p2cVar.b.l(j);
                p2cVar.d.delete(j);
                p2cVar.s.l(j);
                TLRPC.Chat M0 = p2cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    p2cVar.n(0, j, z);
                }
                p2cVar.y(j, true);
                break;
        }
    }

    public /* synthetic */ np2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
