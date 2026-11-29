// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q4b b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ k3b(q4b q4bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = q4bVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        q4b q4bVar = this.b;
        switch (b) {
            case 0:
                s8b s8bVar = q4bVar.D0;
                s8bVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!s8bVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!s8bVar.q(0, arrayList, z)) {
                    q4bVar.m0();
                    q4bVar.r0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = q4bVar.w0;
                ArrayList arrayList3 = q4bVar.v0;
                q4bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        s67 s67Var = (s67) arrayList.get(i3);
                        int i4 = q4bVar.t0.get(s67Var.e1(), -1);
                        if (i4 >= 0 && ((n4b) arrayList3.get(i4)).b() == s67Var.e1()) {
                            ((n4b) arrayList3.get(i4)).b = s67Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            n4b n4bVar = (n4b) arrayList3.get(i);
                            if (n4bVar.b == null) {
                                q4bVar.s0 = n4bVar.b();
                            } else {
                                arrayList2.add(n4bVar);
                                i++;
                            }
                        }
                    }
                    q4bVar.r0();
                    q4bVar.T.setItemAnimator(null);
                    q4bVar.C0.e();
                    break;
                }
                break;
        }
    }
}
