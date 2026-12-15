// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ or2(ov7 ov7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ov7Var;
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
                mj7 s1 = mj7.s1(qr2Var.d);
                long j2 = qr2Var.e;
                nr2 nr2Var = new nr2(qr2Var, b2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new tc(b3), new zz4((Object) s1, j2, (Object) nr2Var, (byte) 3));
                break;
            case 1:
                HashSet hashSet = ((qx7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 2:
                bab babVar = (bab) obj;
                babVar.v1 = j;
                babVar.u1 = j;
                if (z) {
                    gg6 gg6Var = babVar.w1;
                    gg6Var.c = j;
                    babVar.x1.set(gg6Var);
                }
                babVar.C0();
                babVar.z1.a(true, true);
                aab aabVar = babVar.t1;
                if (aabVar != null) {
                    aabVar.setMyPrivacy(babVar.u1);
                    break;
                }
                break;
            case 3:
                vjb vjbVar = (vjb) obj;
                bkb bkbVar = vjbVar.a0;
                if (z) {
                    int i = bkb.T1;
                    mj7.s1(bkbVar.a).c3(Long.valueOf(j), new d24(vjbVar, j, b2), sv7.d3);
                    break;
                } else {
                    int i2 = bkb.T1;
                    mj7.s1(bkbVar.a).e3(0, j, true);
                    break;
                }
            default:
                b9c b9cVar = (b9c) obj;
                b9cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                b9cVar.a.l(j);
                b9cVar.b.l(j);
                b9cVar.d.delete(j);
                b9cVar.s.l(j);
                TLRPC.Chat M0 = b9cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    b9cVar.n(0, j, z);
                }
                b9cVar.y(j, true);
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
