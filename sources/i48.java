// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class i48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ int c;

    public /* synthetic */ i48(o48 o48Var, int i, byte b) {
        this.a = b;
        this.b = o48Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o48 o48Var = this.b;
        switch (b) {
            case 0:
                o48Var.getClass();
                q28.e().k(q28.P4, Integer.valueOf(o48Var.currentAccount));
                o48Var.getNotificationCenter().k(q28.f2, Integer.valueOf(i));
                break;
            case 1:
                q28.e().k(q28.P4, Integer.valueOf(o48Var.currentAccount));
                o48Var.getNotificationCenter().k(q28.f2, Integer.valueOf(i));
                break;
            case 2:
                q28.e().k(q28.P4, Integer.valueOf(o48Var.currentAccount));
                o48Var.getNotificationCenter().k(q28.f2, Integer.valueOf(i));
                break;
            case 3:
                q28.e().k(q28.P4, Integer.valueOf(o48Var.currentAccount));
                o48Var.getNotificationCenter().k(q28.f2, Integer.valueOf(i));
                break;
            case 4:
                if (o48Var.M == 0) {
                    o48Var.w.clear();
                    q28.e().k(q28.m4, new Object[0]);
                }
                q28.e().k(q28.P4, Integer.valueOf(o48Var.currentAccount));
                o48Var.getNotificationCenter().k(q28.f2, Integer.valueOf(i));
                break;
            case 5:
                dv6 dv6Var = o48Var.c;
                ArrayList arrayList = o48Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    hh7 hh7Var = (hh7) arrayList.get(i2);
                    if (hh7Var.J && Math.abs(hh7Var.i1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) dv6Var.f(hh7.E0(hh7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(hh7Var.i1());
                            if (sparseArray.size() <= 0) {
                                dv6Var.l(hh7.E0(hh7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(hh7Var.i1()));
                        o48Var.getMessagesStorage().G(arrayList2, hh7.E0(hh7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    o48Var.Z(false);
                    break;
                }
                break;
            case 6:
                o48Var.getClass();
                dv6 dv6Var2 = new dv6();
                dv6Var2.k(0L, wyg.a(Integer.valueOf(i)));
                o48Var.M(dv6Var2, false);
                break;
            case 7:
                if (z31.a) {
                    lk4.b("set last online from other device = " + i);
                }
                o48Var.P = i;
                break;
            default:
                o48Var.h(i);
                break;
        }
    }
}
