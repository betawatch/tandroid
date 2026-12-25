// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkb b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ hjb(mkb mkbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mkbVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        mkb mkbVar = this.b;
        switch (b) {
            case 0:
                nob nobVar = mkbVar.G0;
                nobVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!nobVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!nobVar.q(0, arrayList, z)) {
                    mkbVar.t0();
                    mkbVar.z0();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = mkbVar.z0;
                ArrayList arrayList3 = mkbVar.y0;
                mkbVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        qh7 qh7Var = (qh7) arrayList.get(i3);
                        int i4 = mkbVar.w0.get(qh7Var.i1(), -1);
                        if (i4 >= 0 && ((kkb) arrayList3.get(i4)).b() == qh7Var.i1()) {
                            ((kkb) arrayList3.get(i4)).b = qh7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            kkb kkbVar = (kkb) arrayList3.get(i);
                            if (kkbVar.b == null) {
                                mkbVar.v0 = kkbVar.b();
                            } else {
                                arrayList2.add(kkbVar);
                                i++;
                            }
                        }
                    }
                    mkbVar.z0();
                    mkbVar.W.setItemAnimator(null);
                    mkbVar.F0.e();
                    break;
                }
                break;
        }
    }
}
