// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class jw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jw7(pw7 pw7Var, int i, byte b) {
        this.a = b;
        this.b = pw7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pw7 pw7Var = this.b;
        switch (b) {
            case 0:
                pw7Var.getClass();
                ru7.e().k(ru7.L4, Integer.valueOf(pw7Var.currentAccount));
                pw7Var.getNotificationCenter().k(ru7.f2, Integer.valueOf(i));
                break;
            case 1:
                ru7.e().k(ru7.L4, Integer.valueOf(pw7Var.currentAccount));
                pw7Var.getNotificationCenter().k(ru7.f2, Integer.valueOf(i));
                break;
            case 2:
                ru7.e().k(ru7.L4, Integer.valueOf(pw7Var.currentAccount));
                pw7Var.getNotificationCenter().k(ru7.f2, Integer.valueOf(i));
                break;
            case 3:
                ru7.e().k(ru7.L4, Integer.valueOf(pw7Var.currentAccount));
                pw7Var.getNotificationCenter().k(ru7.f2, Integer.valueOf(i));
                break;
            case 4:
                if (pw7Var.J == 0) {
                    pw7Var.w.clear();
                    ru7.e().k(ru7.i4, new Object[0]);
                }
                ru7.e().k(ru7.L4, Integer.valueOf(pw7Var.currentAccount));
                pw7Var.getNotificationCenter().k(ru7.f2, Integer.valueOf(i));
                break;
            case 5:
                vn6 vn6Var = pw7Var.c;
                ArrayList arrayList = pw7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    ca7 ca7Var = (ca7) arrayList.get(i2);
                    if (ca7Var.J && Math.abs(ca7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) vn6Var.f(ca7.B0(ca7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(ca7Var.f1());
                            if (sparseArray.size() <= 0) {
                                vn6Var.l(ca7.B0(ca7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(ca7Var.f1()));
                        pw7Var.getMessagesStorage().F(arrayList2, ca7.B0(ca7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    pw7Var.Z(false);
                    break;
                }
                break;
            case 6:
                pw7Var.getClass();
                vn6 vn6Var2 = new vn6();
                vn6Var2.k(0L, q1f.a(Integer.valueOf(i)));
                pw7Var.M(vn6Var2, false);
                break;
            case 7:
                if (o21.a) {
                    lf4.b("set last online from other device = " + i);
                }
                pw7Var.M = i;
                break;
            default:
                pw7Var.h(i);
                break;
        }
    }
}
