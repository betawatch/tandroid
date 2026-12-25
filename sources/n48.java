// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class n48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t48 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n48(t48 t48Var, int i, byte b) {
        this.a = b;
        this.b = t48Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t48 t48Var = this.b;
        switch (b) {
            case 0:
                t48Var.getClass();
                v28.e().k(v28.P4, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(v28.f2, Integer.valueOf(i));
                break;
            case 1:
                v28.e().k(v28.P4, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(v28.f2, Integer.valueOf(i));
                break;
            case 2:
                v28.e().k(v28.P4, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(v28.f2, Integer.valueOf(i));
                break;
            case 3:
                v28.e().k(v28.P4, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(v28.f2, Integer.valueOf(i));
                break;
            case 4:
                if (t48Var.M == 0) {
                    t48Var.w.clear();
                    v28.e().k(v28.m4, new Object[0]);
                }
                v28.e().k(v28.P4, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(v28.f2, Integer.valueOf(i));
                break;
            case 5:
                jv6 jv6Var = t48Var.c;
                ArrayList arrayList = t48Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    qh7 qh7Var = (qh7) arrayList.get(i2);
                    if (qh7Var.J && Math.abs(qh7Var.i1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) jv6Var.f(qh7.E0(qh7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(qh7Var.i1());
                            if (sparseArray.size() <= 0) {
                                jv6Var.l(qh7.E0(qh7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(qh7Var.i1()));
                        t48Var.getMessagesStorage().F(arrayList2, qh7.E0(qh7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    t48Var.Z(false);
                    break;
                }
                break;
            case 6:
                t48Var.getClass();
                jv6 jv6Var2 = new jv6();
                jv6Var2.k(0L, uff.a(Integer.valueOf(i)));
                t48Var.M(jv6Var2, false);
                break;
            case 7:
                if (e41.a) {
                    rk4.b("set last online from other device = " + i);
                }
                t48Var.P = i;
                break;
            default:
                t48Var.h(i);
                break;
        }
    }
}
