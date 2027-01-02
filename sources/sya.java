// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tza b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ sya(tza tzaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                g3b g3bVar = tzaVar.G0;
                g3bVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!g3bVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!g3bVar.q(0, arrayList, z)) {
                    tzaVar.u0();
                    tzaVar.z0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = tzaVar.z0;
                ArrayList arrayList3 = tzaVar.y0;
                tzaVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        n57 n57Var = (n57) arrayList.get(i3);
                        int i4 = tzaVar.w0.get(n57Var.j1(), -1);
                        if (i4 >= 0 && ((rza) arrayList3.get(i4)).b() == n57Var.j1()) {
                            ((rza) arrayList3.get(i4)).b = n57Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            rza rzaVar = (rza) arrayList3.get(i);
                            if (rzaVar.b == null) {
                                tzaVar.v0 = rzaVar.b();
                            } else {
                                arrayList2.add(rzaVar);
                                i++;
                            }
                        }
                    }
                    tzaVar.z0();
                    tzaVar.W.setItemAnimator(null);
                    tzaVar.F0.e();
                    break;
                }
                break;
        }
    }
}
