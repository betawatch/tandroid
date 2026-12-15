// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbb b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ pab(vbb vbbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vbbVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        vbb vbbVar = this.b;
        switch (b) {
            case 0:
                xfb xfbVar = vbbVar.D0;
                xfbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!xfbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!xfbVar.q(0, arrayList, z)) {
                    vbbVar.n0();
                    vbbVar.s0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = vbbVar.w0;
                ArrayList arrayList3 = vbbVar.v0;
                vbbVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        db7 db7Var = (db7) arrayList.get(i3);
                        int i4 = vbbVar.t0.get(db7Var.f1(), -1);
                        if (i4 >= 0 && ((sbb) arrayList3.get(i4)).b() == db7Var.f1()) {
                            ((sbb) arrayList3.get(i4)).b = db7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            sbb sbbVar = (sbb) arrayList3.get(i);
                            if (sbbVar.b == null) {
                                vbbVar.s0 = sbbVar.b();
                            } else {
                                arrayList2.add(sbbVar);
                                i++;
                            }
                        }
                    }
                    vbbVar.s0();
                    vbbVar.T.setItemAnimator(null);
                    vbbVar.C0.e();
                    break;
                }
                break;
        }
    }
}
