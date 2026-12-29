// default package

import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ar2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ar2(ax7 ax7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ax7Var;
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
                cr2 cr2Var = (cr2) obj;
                cr2Var.i = null;
                cr2Var.g.l(j);
                for (int size = cr2Var.j.size() - 1; size >= 0; size--) {
                    if (gj3.n(((vzb) cr2Var.j.get(size)).peer) == j) {
                        cr2Var.j.remove(size);
                    }
                }
                cr2Var.a();
                br2 br2Var = cr2Var.h;
                if (br2Var != null) {
                    br2Var.O();
                }
                mk7 w1 = mk7.w1(cr2Var.d);
                long j2 = cr2Var.e;
                zq2 zq2Var = new zq2(cr2Var, b2);
                svd svdVar = new svd();
                svdVar.community = w1.j1(j2);
                svdVar.peer = w1.n1(j);
                svdVar.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(svdVar, new lc(b3), new b15((Object) w1, j2, (Object) zq2Var, (byte) 3));
                break;
            case 1:
                ((cr7) ((nk4) obj).a).d.h(j, z);
                break;
            case 2:
                HashSet hashSet = ((dz7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 3:
                ((dwa) ((ui2) obj).c).d.h(j, z);
                break;
            case 4:
                cab cabVar = (cab) obj;
                cabVar.y1 = j;
                cabVar.x1 = j;
                if (z) {
                    mg6 mg6Var = cabVar.z1;
                    mg6Var.c = j;
                    cabVar.A1.set(mg6Var);
                }
                cabVar.D0();
                cabVar.C1.a(true, true);
                bab babVar = cabVar.w1;
                if (babVar != null) {
                    babVar.setMyPrivacy(cabVar.x1);
                    break;
                }
                break;
            case 5:
                sjb sjbVar = (sjb) obj;
                xjb xjbVar = sjbVar.d0;
                if (z) {
                    int i = xjb.W1;
                    mk7.w1(xjbVar.a).e3(Long.valueOf(j), new w24(sjbVar, j, b2), ex7.d3);
                    break;
                } else {
                    int i2 = xjb.W1;
                    mk7.w1(xjbVar.a).h3(0, j, true);
                    break;
                }
            default:
                wwe wweVar = (wwe) obj;
                wweVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                wweVar.a.l(j);
                wweVar.b.l(j);
                wweVar.d.delete(j);
                wweVar.b(j);
                bxb O0 = wweVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    wweVar.o(0, j, z);
                }
                wweVar.z(j, true);
                break;
        }
    }

    public /* synthetic */ ar2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
