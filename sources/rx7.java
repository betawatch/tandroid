// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rx7(xx7 xx7Var, int i, byte b) {
        this.a = b;
        this.b = xx7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xx7 xx7Var = this.b;
        switch (b) {
            case 0:
                xx7Var.getClass();
                yv7.e().k(yv7.P4, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(yv7.f2, Integer.valueOf(i));
                break;
            case 1:
                yv7.e().k(yv7.P4, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(yv7.f2, Integer.valueOf(i));
                break;
            case 2:
                yv7.e().k(yv7.P4, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(yv7.f2, Integer.valueOf(i));
                break;
            case 3:
                yv7.e().k(yv7.P4, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(yv7.f2, Integer.valueOf(i));
                break;
            case 4:
                if (xx7Var.M == 0) {
                    xx7Var.w.clear();
                    yv7.e().k(yv7.m4, new Object[0]);
                }
                yv7.e().k(yv7.P4, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(yv7.f2, Integer.valueOf(i));
                break;
            case 5:
                xo6 xo6Var = xx7Var.c;
                ArrayList arrayList = xx7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    xa7 xa7Var = (xa7) arrayList.get(i2);
                    if (xa7Var.J && Math.abs(xa7Var.j1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(xa7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(xa7Var.j1());
                            if (sparseArray.size() <= 0) {
                                xo6Var.l(xa7.E0(xa7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(xa7Var.j1()));
                        xx7Var.getMessagesStorage().G(arrayList2, xa7.E0(xa7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    xx7Var.Z(false);
                    break;
                }
                break;
            case 6:
                xx7Var.getClass();
                xo6 xo6Var2 = new xo6();
                xo6Var2.k(0L, zqh.a(Integer.valueOf(i)));
                xx7Var.M(xo6Var2, false);
                break;
            case 7:
                if (y21.a) {
                    tg4.b("set last online from other device = " + i);
                }
                xx7Var.P = i;
                break;
            default:
                xx7Var.h(i);
                break;
        }
    }
}
