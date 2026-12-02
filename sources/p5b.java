// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w6b b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ p5b(w6b w6bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = w6bVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        w6b w6bVar = this.b;
        switch (b) {
            case 0:
                xab xabVar = w6bVar.D0;
                xabVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!xabVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!xabVar.q(0, arrayList, z)) {
                    w6bVar.m0();
                    w6bVar.r0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = w6bVar.w0;
                ArrayList arrayList3 = w6bVar.v0;
                w6bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        z77 z77Var = (z77) arrayList.get(i3);
                        int i4 = w6bVar.t0.get(z77Var.e1(), -1);
                        if (i4 >= 0 && ((t6b) arrayList3.get(i4)).b() == z77Var.e1()) {
                            ((t6b) arrayList3.get(i4)).b = z77Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            t6b t6bVar = (t6b) arrayList3.get(i);
                            if (t6bVar.b == null) {
                                w6bVar.s0 = t6bVar.b();
                            } else {
                                arrayList2.add(t6bVar);
                                i++;
                            }
                        }
                    }
                    w6bVar.r0();
                    w6bVar.T.setItemAnimator(null);
                    w6bVar.C0.e();
                    break;
                }
                break;
        }
    }
}
