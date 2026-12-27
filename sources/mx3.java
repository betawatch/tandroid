// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mx3 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx3 b;

    public /* synthetic */ mx3(qx3 qx3Var, byte b) {
        this.a = b;
        this.b = qx3Var;
    }

    @Override // ege
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        qx3 qx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    vqb a = ((px3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                qx3Var.c(arrayList3);
                qx3Var.f = false;
                qx3Var.e = true;
                nob S1 = wp7.w1(qx3Var.a).S1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    mob mobVar = new mob(S1, (vqb) obj2);
                    S1.c(mobVar.N, mobVar, S1.b, false);
                }
                q28.f(S1.a).k(q28.E5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                qx3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    vqb a2 = ((px3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        qx3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                qx3Var.c(arrayList7);
                qx3Var.d = false;
                qx3Var.c = true;
                q28.f(qx3Var.a).k(q28.H5, new Object[0]);
                break;
        }
    }
}
