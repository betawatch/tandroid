// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ or2(qv7 qv7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = qv7Var;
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
                qr2 qr2Var = (qr2) obj;
                qr2Var.i = null;
                qr2Var.g.l(j);
                for (int size = qr2Var.j.size() - 1; size >= 0; size--) {
                    if (si3.n(((TL_communities.CommunityPeerRequest) qr2Var.j.get(size)).peer) == j) {
                        qr2Var.j.remove(size);
                    }
                }
                qr2Var.a();
                pr2 pr2Var = qr2Var.h;
                if (pr2Var != null) {
                    pr2Var.Y0();
                }
                oj7 s1 = oj7.s1(qr2Var.d);
                long j2 = qr2Var.e;
                nr2 nr2Var = new nr2(qr2Var, b2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new tc(b3), new b05((Object) s1, j2, (Object) nr2Var, (byte) 3));
                break;
            case 1:
                HashSet hashSet = ((sx7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 2:
                dab dabVar = (dab) obj;
                dabVar.v1 = j;
                dabVar.u1 = j;
                if (z) {
                    ig6 ig6Var = dabVar.w1;
                    ig6Var.c = j;
                    dabVar.x1.set(ig6Var);
                }
                dabVar.C0();
                dabVar.z1.a(true, true);
                cab cabVar = dabVar.t1;
                if (cabVar != null) {
                    cabVar.setMyPrivacy(dabVar.u1);
                    break;
                }
                break;
            case 3:
                xjb xjbVar = (xjb) obj;
                dkb dkbVar = xjbVar.a0;
                if (z) {
                    int i = dkb.T1;
                    oj7.s1(dkbVar.a).c3(Long.valueOf(j), new d24(xjbVar, j, b2), uv7.d3);
                    break;
                } else {
                    int i2 = dkb.T1;
                    oj7.s1(dkbVar.a).e3(0, j, true);
                    break;
                }
            default:
                d9c d9cVar = (d9c) obj;
                d9cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                d9cVar.a.l(j);
                d9cVar.b.l(j);
                d9cVar.d.delete(j);
                d9cVar.s.l(j);
                TLRPC.Chat M0 = d9cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    d9cVar.n(0, j, z);
                }
                d9cVar.y(j, true);
                break;
        }
    }

    public /* synthetic */ or2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
