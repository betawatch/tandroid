// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sbb b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ oab(sbb sbbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sbbVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        sbb sbbVar = this.b;
        switch (b) {
            case 0:
                pfb pfbVar = sbbVar.G0;
                pfbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!pfbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!pfbVar.q(0, arrayList, z)) {
                    sbbVar.u0();
                    sbbVar.z0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = sbbVar.z0;
                ArrayList arrayList3 = sbbVar.y0;
                sbbVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        dc7 dc7Var = (dc7) arrayList.get(i3);
                        int i4 = sbbVar.w0.get(dc7Var.j1(), -1);
                        if (i4 >= 0 && ((qbb) arrayList3.get(i4)).b() == dc7Var.j1()) {
                            ((qbb) arrayList3.get(i4)).b = dc7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            qbb qbbVar = (qbb) arrayList3.get(i);
                            if (qbbVar.b == null) {
                                sbbVar.v0 = qbbVar.b();
                            } else {
                                arrayList2.add(qbbVar);
                                i++;
                            }
                        }
                    }
                    sbbVar.z0();
                    sbbVar.W.setItemAnimator(null);
                    sbbVar.F0.e();
                    break;
                }
                break;
        }
    }
}
