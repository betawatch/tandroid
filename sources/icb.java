// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class icb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdb b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ icb(pdb pdbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pdbVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        pdb pdbVar = this.b;
        switch (b) {
            case 0:
                rhb rhbVar = pdbVar.D0;
                rhbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!rhbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!rhbVar.q(0, arrayList, z)) {
                    pdbVar.m0();
                    pdbVar.s0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = pdbVar.w0;
                ArrayList arrayList3 = pdbVar.v0;
                pdbVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        fc7 fc7Var = (fc7) arrayList.get(i3);
                        int i4 = pdbVar.t0.get(fc7Var.i1(), -1);
                        if (i4 >= 0 && ((mdb) arrayList3.get(i4)).b() == fc7Var.i1()) {
                            ((mdb) arrayList3.get(i4)).b = fc7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            mdb mdbVar = (mdb) arrayList3.get(i);
                            if (mdbVar.b == null) {
                                pdbVar.s0 = mdbVar.b();
                            } else {
                                arrayList2.add(mdbVar);
                                i++;
                            }
                        }
                    }
                    pdbVar.s0();
                    pdbVar.T.setItemAnimator(null);
                    pdbVar.C0.e();
                    break;
                }
                break;
        }
    }
}
