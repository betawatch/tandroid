// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t38 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n38(t38 t38Var, int i, byte b) {
        this.a = b;
        this.b = t38Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t38 t38Var = this.b;
        switch (b) {
            case 0:
                t38Var.getClass();
                v18.e().k(v18.L4, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(v18.f2, Integer.valueOf(i));
                break;
            case 1:
                v18.e().k(v18.L4, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(v18.f2, Integer.valueOf(i));
                break;
            case 2:
                v18.e().k(v18.L4, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(v18.f2, Integer.valueOf(i));
                break;
            case 3:
                v18.e().k(v18.L4, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(v18.f2, Integer.valueOf(i));
                break;
            case 4:
                if (t38Var.M == 0) {
                    t38Var.w.clear();
                    v18.e().k(v18.i4, new Object[0]);
                }
                v18.e().k(v18.L4, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(v18.f2, Integer.valueOf(i));
                break;
            case 5:
                cu6 cu6Var = t38Var.c;
                ArrayList arrayList = t38Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    ug7 ug7Var = (ug7) arrayList.get(i2);
                    if (ug7Var.J && Math.abs(ug7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) cu6Var.f(ug7.B0(ug7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(ug7Var.f1());
                            if (sparseArray.size() <= 0) {
                                cu6Var.l(ug7.B0(ug7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(ug7Var.f1()));
                        t38Var.getMessagesStorage().F(arrayList2, ug7.B0(ug7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    t38Var.Z(false);
                    break;
                }
                break;
            case 6:
                t38Var.getClass();
                cu6 cu6Var2 = new cu6();
                cu6Var2.k(0L, pef.a(Integer.valueOf(i)));
                t38Var.M(cu6Var2, false);
                break;
            case 7:
                if (g31.a) {
                    pj4.b("set last online from other device = " + i);
                }
                t38Var.P = i;
                break;
            default:
                t38Var.h(i);
                break;
        }
    }
}
