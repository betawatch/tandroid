// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class mu3 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu3 b;

    public /* synthetic */ mu3(qu3 qu3Var, byte b) {
        this.a = b;
        this.b = qu3Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        qu3 qu3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    fib a = ((pu3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                qu3Var.c(arrayList3);
                qu3Var.f = false;
                qu3Var.e = true;
                xfb S1 = mk7.w1(qu3Var.a).S1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    wfb wfbVar = new wfb(S1, (fib) obj2);
                    S1.c(wfbVar.N, wfbVar, S1.b, false);
                }
                ex7.f(S1.a).k(ex7.E5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                qu3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    fib a2 = ((pu3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        qu3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                qu3Var.c(arrayList7);
                qu3Var.d = false;
                qu3Var.c = true;
                ex7.f(qu3Var.a).k(ex7.H5, new Object[0]);
                break;
        }
    }
}
