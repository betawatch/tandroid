// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class jv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jv7(qv7 qv7Var, int i, byte b) {
        this.a = b;
        this.b = qv7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qv7 qv7Var = this.b;
        switch (b) {
            case 0:
                qv7Var.getClass();
                rt7.e().k(rt7.L4, Integer.valueOf(qv7Var.currentAccount));
                qv7Var.getNotificationCenter().k(rt7.f2, Integer.valueOf(i));
                break;
            case 1:
                rt7.e().k(rt7.L4, Integer.valueOf(qv7Var.currentAccount));
                qv7Var.getNotificationCenter().k(rt7.f2, Integer.valueOf(i));
                break;
            case 2:
                rt7.e().k(rt7.L4, Integer.valueOf(qv7Var.currentAccount));
                qv7Var.getNotificationCenter().k(rt7.f2, Integer.valueOf(i));
                break;
            case 3:
                rt7.e().k(rt7.L4, Integer.valueOf(qv7Var.currentAccount));
                qv7Var.getNotificationCenter().k(rt7.f2, Integer.valueOf(i));
                break;
            case 4:
                if (qv7Var.J == 0) {
                    qv7Var.w.clear();
                    rt7.e().k(rt7.i4, new Object[0]);
                }
                rt7.e().k(rt7.L4, Integer.valueOf(qv7Var.currentAccount));
                qv7Var.getNotificationCenter().k(rt7.f2, Integer.valueOf(i));
                break;
            case 5:
                lm6 lm6Var = qv7Var.c;
                ArrayList arrayList = qv7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    e97 e97Var = (e97) arrayList.get(i2);
                    if (e97Var.J && Math.abs(e97Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) lm6Var.f(e97.B0(e97Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(e97Var.f1());
                            if (sparseArray.size() <= 0) {
                                lm6Var.l(e97.B0(e97Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(e97Var.f1()));
                        qv7Var.getMessagesStorage().F(arrayList2, e97.B0(e97Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    qv7Var.Z(false);
                    break;
                }
                break;
            case 6:
                qv7Var.getClass();
                lm6 lm6Var2 = new lm6();
                lm6Var2.k(0L, a1f.a(Integer.valueOf(i)));
                qv7Var.M(lm6Var2, false);
                break;
            case 7:
                if (e21.a) {
                    ef4.b("set last online from other device = " + i);
                }
                qv7Var.M = i;
                break;
            default:
                qv7Var.h(i);
                break;
        }
    }
}
