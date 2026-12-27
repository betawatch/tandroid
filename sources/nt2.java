// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nt2(m28 m28Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = m28Var;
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
                pt2 pt2Var = (pt2) obj;
                pt2Var.i = null;
                pt2Var.g.l(j);
                for (int size = pt2Var.j.size() - 1; size >= 0; size--) {
                    if (cm3.n(((b1c) pt2Var.j.get(size)).peer) == j) {
                        pt2Var.j.remove(size);
                    }
                }
                pt2Var.a();
                ot2 ot2Var = pt2Var.h;
                if (ot2Var != null) {
                    ot2Var.T();
                }
                wp7 w1 = wp7.w1(pt2Var.d);
                long j2 = pt2Var.e;
                mt2 mt2Var = new mt2(pt2Var, b2);
                mzc mzcVar = new mzc();
                mzcVar.community = w1.j1(j2);
                mzcVar.peer = w1.n1(j);
                mzcVar.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(mzcVar, new oc(b3), new a55((Object) w1, j2, (Object) mt2Var, (byte) 3));
                break;
            case 1:
                ((nw7) ((jc5) obj).b).d.j(j, z);
                break;
            case 2:
                HashSet hashSet = ((o48) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 3:
                ((l4b) ((fl2) obj).c).d.j(j, z);
                break;
            case 4:
                oib oibVar = (oib) obj;
                oibVar.y1 = j;
                oibVar.x1 = j;
                if (z) {
                    mm6 mm6Var = oibVar.z1;
                    mm6Var.c = j;
                    oibVar.A1.set(mm6Var);
                }
                oibVar.D0();
                oibVar.C1.a(true, true);
                nib nibVar = oibVar.w1;
                if (nibVar != null) {
                    nibVar.setMyPrivacy(oibVar.x1);
                    break;
                }
                break;
            case 5:
                lsb lsbVar = (lsb) obj;
                qsb qsbVar = lsbVar.d0;
                if (z) {
                    int i = qsb.W1;
                    wp7.w1(qsbVar.a).g3(Long.valueOf(j), new y54(lsbVar, j, b2), q28.d3);
                    break;
                } else {
                    int i2 = qsb.W1;
                    wp7.w1(qsbVar.a).j3(0, j, true);
                    break;
                }
            default:
                h1e h1eVar = (h1e) obj;
                h1eVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                h1eVar.a.l(j);
                h1eVar.b.l(j);
                h1eVar.d.delete(j);
                h1eVar.b(j);
                TLRPC.Chat O0 = h1eVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    h1eVar.o(0, j, z);
                }
                h1eVar.z(j, true);
                break;
        }
    }

    public /* synthetic */ nt2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
