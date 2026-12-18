// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ njb b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ iib(njb njbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = njbVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        njb njbVar = this.b;
        switch (b) {
            case 0:
                onb onbVar = njbVar.G0;
                onbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!onbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!onbVar.q(0, arrayList, z)) {
                    njbVar.t0();
                    njbVar.y0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = njbVar.z0;
                ArrayList arrayList3 = njbVar.y0;
                njbVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ug7 ug7Var = (ug7) arrayList.get(i3);
                        int i4 = njbVar.w0.get(ug7Var.f1(), -1);
                        if (i4 >= 0 && ((ljb) arrayList3.get(i4)).b() == ug7Var.f1()) {
                            ((ljb) arrayList3.get(i4)).b = ug7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            ljb ljbVar = (ljb) arrayList3.get(i);
                            if (ljbVar.b == null) {
                                njbVar.v0 = ljbVar.b();
                            } else {
                                arrayList2.add(ljbVar);
                                i++;
                            }
                        }
                    }
                    njbVar.y0();
                    njbVar.W.setItemAnimator(null);
                    njbVar.F0.e();
                    break;
                }
                break;
        }
    }
}
