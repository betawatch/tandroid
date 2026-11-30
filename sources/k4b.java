// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5b b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ k4b(q5b q5bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = q5bVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                s9b s9bVar = q5bVar.D0;
                s9bVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!s9bVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!s9bVar.q(0, arrayList, z)) {
                    q5bVar.l0();
                    q5bVar.q0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = q5bVar.w0;
                ArrayList arrayList3 = q5bVar.v0;
                q5bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        a77 a77Var = (a77) arrayList.get(i3);
                        int i4 = q5bVar.t0.get(a77Var.e1(), -1);
                        if (i4 >= 0 && ((n5b) arrayList3.get(i4)).b() == a77Var.e1()) {
                            ((n5b) arrayList3.get(i4)).b = a77Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            n5b n5bVar = (n5b) arrayList3.get(i);
                            if (n5bVar.b == null) {
                                q5bVar.s0 = n5bVar.b();
                            } else {
                                arrayList2.add(n5bVar);
                                i++;
                            }
                        }
                    }
                    q5bVar.q0();
                    q5bVar.T.setItemAnimator(null);
                    q5bVar.C0.e();
                    break;
                }
                break;
        }
    }
}
