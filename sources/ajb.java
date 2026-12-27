// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ajb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkb b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ajb(fkb fkbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fkbVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        fkb fkbVar = this.b;
        switch (b) {
            case 0:
                gob gobVar = fkbVar.G0;
                gobVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!gobVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!gobVar.q(0, arrayList, z)) {
                    fkbVar.u0();
                    fkbVar.z0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = fkbVar.z0;
                ArrayList arrayList3 = fkbVar.y0;
                fkbVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        hh7 hh7Var = (hh7) arrayList.get(i3);
                        int i4 = fkbVar.w0.get(hh7Var.i1(), -1);
                        if (i4 >= 0 && ((dkb) arrayList3.get(i4)).b() == hh7Var.i1()) {
                            ((dkb) arrayList3.get(i4)).b = hh7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            dkb dkbVar = (dkb) arrayList3.get(i);
                            if (dkbVar.b == null) {
                                fkbVar.v0 = dkbVar.b();
                            } else {
                                arrayList2.add(dkbVar);
                                i++;
                            }
                        }
                    }
                    fkbVar.z0();
                    fkbVar.W.setItemAnimator(null);
                    fkbVar.F0.e();
                    break;
                }
                break;
        }
    }
}
