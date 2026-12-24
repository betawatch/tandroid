// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class py7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ py7(vy7 vy7Var, int i, byte b) {
        this.a = b;
        this.b = vy7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vy7 vy7Var = this.b;
        switch (b) {
            case 0:
                vy7Var.getClass();
                xw7.e().k(xw7.O4, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(xw7.f2, Integer.valueOf(i));
                break;
            case 1:
                xw7.e().k(xw7.O4, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(xw7.f2, Integer.valueOf(i));
                break;
            case 2:
                xw7.e().k(xw7.O4, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(xw7.f2, Integer.valueOf(i));
                break;
            case 3:
                xw7.e().k(xw7.O4, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(xw7.f2, Integer.valueOf(i));
                break;
            case 4:
                if (vy7Var.J == 0) {
                    vy7Var.w.clear();
                    xw7.e().k(xw7.l4, new Object[0]);
                }
                xw7.e().k(xw7.O4, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(xw7.f2, Integer.valueOf(i));
                break;
            case 5:
                kp6 kp6Var = vy7Var.c;
                ArrayList arrayList = vy7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    fc7 fc7Var = (fc7) arrayList.get(i2);
                    if (fc7Var.J && Math.abs(fc7Var.i1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) kp6Var.f(fc7.E0(fc7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(fc7Var.i1());
                            if (sparseArray.size() <= 0) {
                                kp6Var.l(fc7.E0(fc7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(fc7Var.i1()));
                        vy7Var.getMessagesStorage().F(arrayList2, fc7.E0(fc7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    vy7Var.Z(false);
                    break;
                }
                break;
            case 6:
                vy7Var.getClass();
                kp6 kp6Var2 = new kp6();
                kp6Var2.k(0L, f7f.a(Integer.valueOf(i)));
                vy7Var.M(kp6Var2, false);
                break;
            case 7:
                if (l21.a) {
                    zf4.b("set last online from other device = " + i);
                }
                vy7Var.M = i;
                break;
            default:
                vy7Var.h(i);
                break;
        }
    }
}
