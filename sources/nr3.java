// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class nr3 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr3 b;

    public /* synthetic */ nr3(rr3 rr3Var, byte b) {
        this.a = b;
        this.b = rr3Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        rr3 rr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    s5b a = ((qr3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                rr3Var.c(arrayList3);
                rr3Var.f = false;
                rr3Var.e = true;
                o3b S1 = rd7.w1(rr3Var.a).S1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    n3b n3bVar = new n3b(S1, (s5b) obj2);
                    S1.c(n3bVar.N, n3bVar, S1.b, false);
                }
                jq7.f(S1.a).k(jq7.E5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                rr3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    s5b a2 = ((qr3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        rr3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                rr3Var.c(arrayList7);
                rr3Var.d = false;
                rr3Var.c = true;
                jq7.f(rr3Var.a).k(jq7.H5, new Object[0]);
                break;
        }
    }
}
