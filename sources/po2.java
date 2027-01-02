// default package

import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class po2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ po2(fq7 fq7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = fq7Var;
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
                ro2 ro2Var = (ro2) obj;
                ro2Var.i = null;
                ro2Var.g.l(j);
                for (int size = ro2Var.j.size() - 1; size >= 0; size--) {
                    if (pth.n(((lpb) ro2Var.j.get(size)).peer) == j) {
                        ro2Var.j.remove(size);
                    }
                }
                ro2Var.a();
                qo2 qo2Var = ro2Var.h;
                if (qo2Var != null) {
                    qo2Var.X();
                }
                rd7 w1 = rd7.w1(ro2Var.d);
                long j2 = ro2Var.e;
                oo2 oo2Var = new oo2(ro2Var, b2);
                z4e z4eVar = new z4e();
                z4eVar.community = w1.j1(j2);
                z4eVar.peer = w1.n1(j);
                z4eVar.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(z4eVar, new mc(b3), new rw4((Object) w1, j2, (Object) oo2Var, (byte) 3));
                break;
            case 1:
                ((ik7) ((ya3) obj).b).d.i(j, z);
                break;
            case 2:
                HashSet hashSet = ((is7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 3:
                ((pka) ((mg2) obj).c).d.i(j, z);
                break;
            case 4:
                fya fyaVar = (fya) obj;
                fyaVar.y1 = j;
                fyaVar.x1 = j;
                if (z) {
                    wa6 wa6Var = fyaVar.z1;
                    wa6Var.c = j;
                    fyaVar.A1.set(wa6Var);
                }
                fyaVar.D0();
                fyaVar.C1.a(true, true);
                eya eyaVar = fyaVar.w1;
                if (eyaVar != null) {
                    eyaVar.setMyPrivacy(fyaVar.x1);
                    break;
                }
                break;
            case 5:
                e7b e7bVar = (e7b) obj;
                j7b j7bVar = e7bVar.d0;
                if (z) {
                    int i = j7b.W1;
                    rd7.w1(j7bVar.a).e3(Long.valueOf(j), new mz3(e7bVar, j, b2), jq7.d3);
                    break;
                } else {
                    int i2 = j7b.W1;
                    rd7.w1(j7bVar.a).h3(0, j, true);
                    break;
                }
            default:
                t5f t5fVar = (t5f) obj;
                t5fVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                t5fVar.a.l(j);
                t5fVar.b.l(j);
                t5fVar.d.delete(j);
                t5fVar.b(j);
                jlb O0 = t5fVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    t5fVar.o(0, j, z);
                }
                t5fVar.z(j, true);
                break;
        }
    }

    public /* synthetic */ po2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
