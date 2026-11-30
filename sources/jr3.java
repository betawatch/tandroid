// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jr3 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr3 b;

    public /* synthetic */ jr3(nr3 nr3Var, byte b) {
        this.a = b;
        this.b = nr3Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        nr3 nr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    zbb a = ((mr3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                nr3Var.c(arrayList3);
                nr3Var.f = false;
                nr3Var.e = true;
                z9b O1 = ef7.s1(nr3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    y9b y9bVar = new y9b(O1, (zbb) obj2);
                    O1.c(y9bVar.K, y9bVar, O1.b, false);
                }
                lq7.f(O1.a).k(lq7.y5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                nr3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    zbb a2 = ((mr3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        nr3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                nr3Var.c(arrayList7);
                nr3Var.d = false;
                nr3Var.c = true;
                lq7.f(nr3Var.a).k(lq7.B5, new Object[0]);
                break;
        }
    }
}
