// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class dt3 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht3 b;

    public /* synthetic */ dt3(ht3 ht3Var, byte b) {
        this.a = b;
        this.b = ht3Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        ht3 ht3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ufb a = ((gt3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                ht3Var.c(arrayList3);
                ht3Var.f = false;
                ht3Var.e = true;
                vdb O1 = qh7.s1(ht3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    udb udbVar = new udb(O1, (ufb) obj2);
                    O1.c(udbVar.K, udbVar, O1.b, false);
                }
                yt7.f(O1.a).k(yt7.A5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                ht3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    ufb a2 = ((gt3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        ht3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                ht3Var.c(arrayList7);
                ht3Var.d = false;
                ht3Var.c = true;
                yt7.f(ht3Var.a).k(yt7.D5, new Object[0]);
                break;
        }
    }
}
