// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class gr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gr7(nr7 nr7Var, int i, byte b) {
        this.a = b;
        this.b = nr7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
                nr7Var.getClass();
                op7.e().k(op7.J4, Integer.valueOf(nr7Var.currentAccount));
                nr7Var.getNotificationCenter().k(op7.d2, Integer.valueOf(i));
                break;
            case 1:
                op7.e().k(op7.J4, Integer.valueOf(nr7Var.currentAccount));
                nr7Var.getNotificationCenter().k(op7.d2, Integer.valueOf(i));
                break;
            case 2:
                op7.e().k(op7.J4, Integer.valueOf(nr7Var.currentAccount));
                nr7Var.getNotificationCenter().k(op7.d2, Integer.valueOf(i));
                break;
            case 3:
                op7.e().k(op7.J4, Integer.valueOf(nr7Var.currentAccount));
                nr7Var.getNotificationCenter().k(op7.d2, Integer.valueOf(i));
                break;
            case 4:
                if (nr7Var.J == 0) {
                    nr7Var.w.clear();
                    op7.e().k(op7.g4, new Object[0]);
                }
                op7.e().k(op7.J4, Integer.valueOf(nr7Var.currentAccount));
                nr7Var.getNotificationCenter().k(op7.d2, Integer.valueOf(i));
                break;
            case 5:
                zj6 zj6Var = nr7Var.c;
                ArrayList arrayList = nr7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    s67 s67Var = (s67) arrayList.get(i2);
                    if (s67Var.J && Math.abs(s67Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) zj6Var.f(s67.B0(s67Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(s67Var.e1());
                            if (sparseArray.size() <= 0) {
                                zj6Var.l(s67.B0(s67Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(s67Var.e1()));
                        nr7Var.getMessagesStorage().F(arrayList2, s67.B0(s67Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    nr7Var.Z(false);
                    break;
                }
                break;
            case 6:
                nr7Var.getClass();
                zj6 zj6Var2 = new zj6();
                zj6Var2.k(0L, yve.a(Integer.valueOf(i)));
                nr7Var.M(zj6Var2, false);
                break;
            case 7:
                if (f21.a) {
                    fd4.b("set last online from other device = " + i);
                }
                nr7Var.M = i;
                break;
            default:
                nr7Var.h(i);
                break;
        }
    }
}
