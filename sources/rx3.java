// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class rx3 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx3 b;

    public /* synthetic */ rx3(vx3 vx3Var, byte b) {
        this.a = b;
        this.b = vx3Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        vx3 vx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    crb a = ((ux3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                vx3Var.c(arrayList3);
                vx3Var.f = false;
                vx3Var.e = true;
                uob S1 = cq7.w1(vx3Var.a).S1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    tob tobVar = new tob(S1, (crb) obj2);
                    S1.c(tobVar.N, tobVar, S1.b, false);
                }
                v28.f(S1.a).k(v28.E5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                vx3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    crb a2 = ((ux3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        vx3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                vx3Var.c(arrayList7);
                vx3Var.d = false;
                vx3Var.c = true;
                v28.f(vx3Var.a).k(v28.H5, new Object[0]);
                break;
        }
    }
}
