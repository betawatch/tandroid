// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cs7(is7 is7Var, int i, byte b) {
        this.a = b;
        this.b = is7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        is7 is7Var = this.b;
        switch (b) {
            case 0:
                is7Var.getClass();
                jq7.e().k(jq7.P4, Integer.valueOf(is7Var.currentAccount));
                is7Var.getNotificationCenter().k(jq7.f2, Integer.valueOf(i));
                break;
            case 1:
                jq7.e().k(jq7.P4, Integer.valueOf(is7Var.currentAccount));
                is7Var.getNotificationCenter().k(jq7.f2, Integer.valueOf(i));
                break;
            case 2:
                jq7.e().k(jq7.P4, Integer.valueOf(is7Var.currentAccount));
                is7Var.getNotificationCenter().k(jq7.f2, Integer.valueOf(i));
                break;
            case 3:
                jq7.e().k(jq7.P4, Integer.valueOf(is7Var.currentAccount));
                is7Var.getNotificationCenter().k(jq7.f2, Integer.valueOf(i));
                break;
            case 4:
                if (is7Var.M == 0) {
                    is7Var.w.clear();
                    jq7.e().k(jq7.m4, new Object[0]);
                }
                jq7.e().k(jq7.P4, Integer.valueOf(is7Var.currentAccount));
                is7Var.getNotificationCenter().k(jq7.f2, Integer.valueOf(i));
                break;
            case 5:
                xj6 xj6Var = is7Var.c;
                ArrayList arrayList = is7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    n57 n57Var = (n57) arrayList.get(i2);
                    if (n57Var.J && Math.abs(n57Var.j1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) xj6Var.f(n57.E0(n57Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(n57Var.j1());
                            if (sparseArray.size() <= 0) {
                                xj6Var.l(n57.E0(n57Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(n57Var.j1()));
                        is7Var.getMessagesStorage().H(arrayList2, n57.E0(n57Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    is7Var.e0(false);
                    break;
                }
                break;
            case 6:
                is7Var.getClass();
                xj6 xj6Var2 = new xj6();
                xj6Var2.k(0L, z2i.a(Integer.valueOf(i)));
                is7Var.R(xj6Var2, false);
                break;
            case 7:
                if (i21.a) {
                    xc4.b("set last online from other device = " + i);
                }
                is7Var.P = i;
                break;
            default:
                is7Var.h(i);
                break;
        }
    }
}
