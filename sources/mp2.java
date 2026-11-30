// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mp2(ap7 ap7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ap7Var;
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
                op2 op2Var = (op2) obj;
                op2Var.i = null;
                op2Var.g.l(j);
                for (int size = op2Var.j.size() - 1; size >= 0; size--) {
                    if (fg3.n(((TL_communities.CommunityPeerRequest) op2Var.j.get(size)).peer) == j) {
                        op2Var.j.remove(size);
                    }
                }
                op2Var.a();
                np2 np2Var = op2Var.h;
                if (np2Var != null) {
                    np2Var.W();
                }
                ce7 s1 = ce7.s1(op2Var.d);
                long j2 = op2Var.e;
                lp2 lp2Var = new lp2(op2Var, b2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new hc(b3), new fw4((Object) s1, j2, (Object) lp2Var, (byte) 3));
                break;
            case 1:
                HashSet hashSet = ((dr7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 2:
                s2b s2bVar = (s2b) obj;
                s2bVar.z1 = j;
                s2bVar.y1 = j;
                if (z) {
                    qa6 qa6Var = s2bVar.A1;
                    qa6Var.c = j;
                    s2bVar.B1.set(qa6Var);
                }
                s2bVar.I0();
                s2bVar.D1.a(true, true);
                r2b r2bVar = s2bVar.x1;
                if (r2bVar != null) {
                    r2bVar.setMyPrivacy(s2bVar.y1);
                    break;
                }
                break;
            case 3:
                jcb jcbVar = (jcb) obj;
                ocb ocbVar = jcbVar.a0;
                if (z) {
                    int i = ocb.X1;
                    ce7.s1(ocbVar.a).c3(Long.valueOf(j), new lz3(jcbVar, j, b2), ep7.d3);
                    break;
                } else {
                    int i2 = ocb.X1;
                    ce7.s1(ocbVar.a).e3(0, j, true);
                    break;
                }
            default:
                h1c h1cVar = (h1c) obj;
                h1cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                h1cVar.a.l(j);
                h1cVar.b.l(j);
                h1cVar.d.delete(j);
                h1cVar.s.l(j);
                TLRPC.Chat M0 = h1cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    h1cVar.n(0, j, z);
                }
                h1cVar.y(j, true);
                break;
        }
    }

    public /* synthetic */ mp2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
