// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds3 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs3 b;

    public /* synthetic */ ds3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ddb a = ((gs3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                hs3Var.c(arrayList3);
                hs3Var.f = false;
                hs3Var.e = true;
                ebb O1 = fg7.s1(hs3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    dbb dbbVar = new dbb(O1, (ddb) obj2);
                    O1.c(dbbVar.K, dbbVar, O1.b, false);
                }
                or7.f(O1.a).k(or7.y5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                hs3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    ddb a2 = ((gs3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        hs3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                hs3Var.c(arrayList7);
                hs3Var.d = false;
                hs3Var.c = true;
                or7.f(hs3Var.a).k(or7.B5, new Object[0]);
                break;
        }
    }
}
