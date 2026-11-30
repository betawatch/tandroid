// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class es7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ es7(ls7 ls7Var, int i, byte b) {
        this.a = b;
        this.b = ls7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ls7Var.getClass();
                lq7.e().k(lq7.J4, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(lq7.d2, Integer.valueOf(i));
                break;
            case 1:
                lq7.e().k(lq7.J4, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(lq7.d2, Integer.valueOf(i));
                break;
            case 2:
                lq7.e().k(lq7.J4, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(lq7.d2, Integer.valueOf(i));
                break;
            case 3:
                lq7.e().k(lq7.J4, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(lq7.d2, Integer.valueOf(i));
                break;
            case 4:
                if (ls7Var.J == 0) {
                    ls7Var.w.clear();
                    lq7.e().k(lq7.g4, new Object[0]);
                }
                lq7.e().k(lq7.J4, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(lq7.d2, Integer.valueOf(i));
                break;
            case 5:
                ik6 ik6Var = ls7Var.c;
                ArrayList arrayList = ls7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    a77 a77Var = (a77) arrayList.get(i2);
                    if (a77Var.J && Math.abs(a77Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) ik6Var.f(a77.B0(a77Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(a77Var.e1());
                            if (sparseArray.size() <= 0) {
                                ik6Var.l(a77.B0(a77Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(a77Var.e1()));
                        ls7Var.getMessagesStorage().F(arrayList2, a77.B0(a77Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    ls7Var.Z(false);
                    break;
                }
                break;
            case 6:
                ls7Var.getClass();
                ik6 ik6Var2 = new ik6();
                ik6Var2.k(0L, gxe.a(Integer.valueOf(i)));
                ls7Var.M(ik6Var2, false);
                break;
            case 7:
                if (g11.a) {
                    ed4.b("set last online from other device = " + i);
                }
                ls7Var.M = i;
                break;
            default:
                ls7Var.h(i);
                break;
        }
    }
}
