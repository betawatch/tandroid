// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gr3 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr3 b;

    public /* synthetic */ gr3(kr3 kr3Var, byte b) {
        this.a = b;
        this.b = kr3Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        kr3 kr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    rab a = ((jr3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                kr3Var.c(arrayList3);
                kr3Var.f = false;
                kr3Var.e = true;
                s8b O1 = ce7.s1(kr3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    r8b r8bVar = new r8b(O1, (rab) obj2);
                    O1.c(r8bVar.K, r8bVar, O1.b, false);
                }
                ep7.f(O1.a).k(ep7.y5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                kr3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    rab a2 = ((jr3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        kr3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                kr3Var.c(arrayList7);
                kr3Var.d = false;
                kr3Var.c = true;
                ep7.f(kr3Var.a).k(ep7.B5, new Object[0]);
                break;
        }
    }
}
