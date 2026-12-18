// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ts2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ts2(r18 r18Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = r18Var;
        this.c = z;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        boolean z = this.c;
        long j = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                vs2 vs2Var = (vs2) obj;
                vs2Var.i = null;
                vs2Var.g.l(j);
                for (int size = vs2Var.j.size() - 1; size >= 0; size--) {
                    if (gl3.n(((TL_communities.CommunityPeerRequest) vs2Var.j.get(size)).peer) == j) {
                        vs2Var.j.remove(size);
                    }
                }
                vs2Var.a();
                us2 us2Var = vs2Var.h;
                if (us2Var != null) {
                    us2Var.y();
                }
                ep7 s1 = ep7.s1(vs2Var.d);
                long j2 = vs2Var.e;
                ss2 ss2Var = new ss2(vs2Var, b2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new tc(b3), new c45((Object) s1, j2, (Object) ss2Var, (byte) 3));
                break;
            case 1:
                ((uv7) ((hn4) obj).b).d.i(j, z);
                break;
            case 2:
                HashSet hashSet = ((t38) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 3:
                ((v3b) ((mk2) obj).c).d.i(j, z);
                break;
            case 4:
                whb whbVar = (whb) obj;
                whbVar.y1 = j;
                whbVar.x1 = j;
                if (z) {
                    ml6 ml6Var = whbVar.z1;
                    ml6Var.c = j;
                    whbVar.A1.set(ml6Var);
                }
                whbVar.C0();
                whbVar.C1.a(true, true);
                vhb vhbVar = whbVar.w1;
                if (vhbVar != null) {
                    vhbVar.setMyPrivacy(whbVar.x1);
                    break;
                }
                break;
            case 5:
                prb prbVar = (prb) obj;
                urb urbVar = prbVar.d0;
                if (z) {
                    int i = urb.W1;
                    ep7.s1(urbVar.a).c3(Long.valueOf(j), new y44(prbVar, j, b2), v18.d3);
                    break;
                } else {
                    int i2 = urb.W1;
                    ep7.s1(urbVar.a).e3(0, j, true);
                    break;
                }
            default:
                khc khcVar = (khc) obj;
                khcVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                khcVar.a.l(j);
                khcVar.b.l(j);
                khcVar.d.delete(j);
                khcVar.s.l(j);
                TLRPC.Chat M0 = khcVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    khcVar.n(0, j, z);
                }
                khcVar.y(j, true);
                break;
        }
    }

    public /* synthetic */ ts2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
