// default package

import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class lp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lp2(ss7 ss7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ss7Var;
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
                np2 np2Var = (np2) obj;
                np2Var.i = null;
                np2Var.g.l(j);
                for (int size = np2Var.j.size() - 1; size >= 0; size--) {
                    if (nth.n(((fub) np2Var.j.get(size)).peer) == j) {
                        np2Var.j.remove(size);
                    }
                }
                np2Var.a();
                mp2 mp2Var = np2Var.h;
                if (mp2Var != null) {
                    mp2Var.D0();
                }
                gg7 w1 = gg7.w1(np2Var.d);
                long j2 = np2Var.e;
                kp2 kp2Var = new kp2(np2Var, b2);
                u4e u4eVar = new u4e();
                u4eVar.community = w1.j1(j2);
                u4eVar.peer = w1.n1(j);
                u4eVar.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(u4eVar, new mc(b3), new ly4((Object) w1, j2, (Object) kp2Var, (byte) 3));
                break;
            case 1:
                ((xm7) ((ej4) obj).b).d.h(j, z);
                break;
            case 2:
                HashSet hashSet = ((vu7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 3:
                ((mpa) ((hh2) obj).c).d.h(j, z);
                break;
            case 4:
                e3b e3bVar = (e3b) obj;
                e3bVar.y1 = j;
                e3bVar.x1 = j;
                if (z) {
                    yc6 yc6Var = e3bVar.z1;
                    yc6Var.c = j;
                    e3bVar.A1.set(yc6Var);
                }
                e3bVar.C0();
                e3bVar.C1.a(true, true);
                d3b d3bVar = e3bVar.w1;
                if (d3bVar != null) {
                    d3bVar.setMyPrivacy(e3bVar.x1);
                    break;
                }
                break;
            case 5:
                ncb ncbVar = (ncb) obj;
                tcb tcbVar = ncbVar.d0;
                if (z) {
                    int i = tcb.W1;
                    gg7.w1(tcbVar.a).e3(Long.valueOf(j), new c14(ncbVar, j, b2), ws7.d3);
                    break;
                } else {
                    int i2 = tcb.W1;
                    gg7.w1(tcbVar.a).h3(0, j, true);
                    break;
                }
            default:
                r5f r5fVar = (r5f) obj;
                r5fVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                r5fVar.a.l(j);
                r5fVar.b.l(j);
                r5fVar.d.delete(j);
                r5fVar.b(j);
                iqb O0 = r5fVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    r5fVar.o(0, j, z);
                }
                r5fVar.z(j, true);
                break;
        }
    }

    public /* synthetic */ lp2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
