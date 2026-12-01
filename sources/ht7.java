// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ht7(ot7 ot7Var, int i, byte b) {
        this.a = b;
        this.b = ot7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ot7 ot7Var = this.b;
        switch (b) {
            case 0:
                ot7Var.getClass();
                nr7.e().k(nr7.J4, Integer.valueOf(ot7Var.currentAccount));
                ot7Var.getNotificationCenter().k(nr7.d2, Integer.valueOf(i));
                break;
            case 1:
                nr7.e().k(nr7.J4, Integer.valueOf(ot7Var.currentAccount));
                ot7Var.getNotificationCenter().k(nr7.d2, Integer.valueOf(i));
                break;
            case 2:
                nr7.e().k(nr7.J4, Integer.valueOf(ot7Var.currentAccount));
                ot7Var.getNotificationCenter().k(nr7.d2, Integer.valueOf(i));
                break;
            case 3:
                nr7.e().k(nr7.J4, Integer.valueOf(ot7Var.currentAccount));
                ot7Var.getNotificationCenter().k(nr7.d2, Integer.valueOf(i));
                break;
            case 4:
                if (ot7Var.J == 0) {
                    ot7Var.w.clear();
                    nr7.e().k(nr7.g4, new Object[0]);
                }
                nr7.e().k(nr7.J4, Integer.valueOf(ot7Var.currentAccount));
                ot7Var.getNotificationCenter().k(nr7.d2, Integer.valueOf(i));
                break;
            case 5:
                gl6 gl6Var = ot7Var.c;
                ArrayList arrayList = ot7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    a87 a87Var = (a87) arrayList.get(i2);
                    if (a87Var.J && Math.abs(a87Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) gl6Var.f(a87.B0(a87Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(a87Var.e1());
                            if (sparseArray.size() <= 0) {
                                gl6Var.l(a87.B0(a87Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(a87Var.e1()));
                        ot7Var.getMessagesStorage().F(arrayList2, a87.B0(a87Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    ot7Var.Z(false);
                    break;
                }
                break;
            case 6:
                ot7Var.getClass();
                gl6 gl6Var2 = new gl6();
                gl6Var2.k(0L, lye.a(Integer.valueOf(i)));
                ot7Var.M(gl6Var2, false);
                break;
            case 7:
                if (r11.a) {
                    ae4.b("set last online from other device = " + i);
                }
                ot7Var.M = i;
                break;
            default:
                ot7Var.h(i);
                break;
        }
    }
}
