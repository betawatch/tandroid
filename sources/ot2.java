// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ot2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ot2(a38 a38Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = a38Var;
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
                qt2 qt2Var = (qt2) obj;
                qt2Var.i = null;
                qt2Var.g.l(j);
                for (int size = qt2Var.j.size() - 1; size >= 0; size--) {
                    if (dm3.n(((i2c) qt2Var.j.get(size)).peer) == j) {
                        qt2Var.j.remove(size);
                    }
                }
                qt2Var.a();
                pt2 pt2Var = qt2Var.h;
                if (pt2Var != null) {
                    pt2Var.T();
                }
                kq7 w1 = kq7.w1(qt2Var.d);
                long j2 = qt2Var.e;
                nt2 nt2Var = new nt2(qt2Var, b2);
                u0d u0dVar = new u0d();
                u0dVar.community = w1.j1(j2);
                u0dVar.peer = w1.n1(j);
                u0dVar.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(u0dVar, new oc(b3), new b55((Object) w1, j2, (Object) nt2Var, (byte) 3));
                break;
            case 1:
                ((bx7) ((kc5) obj).b).d.j(j, z);
                break;
            case 2:
                HashSet hashSet = ((c58) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 3:
                ((k5b) ((gl2) obj).c).d.j(j, z);
                break;
            case 4:
                njb njbVar = (njb) obj;
                njbVar.y1 = j;
                njbVar.x1 = j;
                if (z) {
                    om6 om6Var = njbVar.z1;
                    om6Var.c = j;
                    njbVar.A1.set(om6Var);
                }
                njbVar.D0();
                njbVar.C1.a(true, true);
                mjb mjbVar = njbVar.w1;
                if (mjbVar != null) {
                    mjbVar.setMyPrivacy(njbVar.x1);
                    break;
                }
                break;
            case 5:
                ktb ktbVar = (ktb) obj;
                ptb ptbVar = ktbVar.d0;
                if (z) {
                    int i = ptb.W1;
                    kq7.w1(ptbVar.a).g3(Long.valueOf(j), new z54(ktbVar, j, b2), e38.d3);
                    break;
                } else {
                    int i2 = ptb.W1;
                    kq7.w1(ptbVar.a).j3(0, j, true);
                    break;
                }
            default:
                u2e u2eVar = (u2e) obj;
                u2eVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                u2eVar.a.l(j);
                u2eVar.b.l(j);
                u2eVar.d.delete(j);
                u2eVar.b(j);
                TLRPC.Chat O0 = u2eVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    u2eVar.o(0, j, z);
                }
                u2eVar.z(j, true);
                break;
        }
    }

    public /* synthetic */ ot2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
