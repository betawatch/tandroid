// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx3 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx3 b;

    public /* synthetic */ tx3(xx3 xx3Var, byte b) {
        this.a = b;
        this.b = xx3Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        xx3 xx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    bsb a = ((wx3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                xx3Var.c(arrayList3);
                xx3Var.f = false;
                xx3Var.e = true;
                upb R1 = pq7.v1(xx3Var.a).R1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    tpb tpbVar = new tpb(R1, (bsb) obj2);
                    R1.c(tpbVar.N, tpbVar, R1.b, false);
                }
                j38.f(R1.a).k(j38.E5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                xx3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    bsb a2 = ((wx3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        xx3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                xx3Var.c(arrayList7);
                xx3Var.d = false;
                xx3Var.c = true;
                j38.f(xx3Var.a).k(j38.H5, new Object[0]);
                break;
        }
    }
}
