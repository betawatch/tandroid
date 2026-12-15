// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class dx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ dx7(mx7 mx7Var, long j, int i, byte b) {
        this.a = b;
        this.b = mx7Var;
        this.c = j;
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        boolean z2;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.d;
        long j = this.c;
        mx7 mx7Var = this.b;
        byte b3 = 1;
        switch (b) {
            case 0:
                ro6 ro6Var = mx7Var.c;
                ArrayList arrayList = mx7Var.a;
                ro6 ro6Var2 = mx7Var.F;
                lx7 lx7Var = (lx7) ro6Var2.f(j);
                if (lx7Var != null) {
                    HashMap hashMap = lx7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        ro6Var2.l(j);
                        mx7Var.E.remove(lx7Var);
                        wl7 messagesStorage = mx7Var.getMessagesStorage();
                        messagesStorage.a.b(new xk7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            xa7 xa7Var = (xa7) arrayList.get(i);
                            if (xa7Var != null && xa7Var.N && xa7Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) ro6Var.f(xa7.B0(xa7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(xa7Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        ro6Var.l(xa7.B0(xa7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            mx7Var.Z(false);
                            break;
                        }
                    } else {
                        wl7 messagesStorage2 = mx7Var.getMessagesStorage();
                        messagesStorage2.a.b(new cl7(messagesStorage2, lx7Var, b3));
                    }
                }
                z = false;
                i = 0;
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                break;
            default:
                ro6 ro6Var3 = mx7Var.c;
                ArrayList arrayList2 = mx7Var.a;
                ro6 ro6Var4 = mx7Var.F;
                lx7 lx7Var2 = (lx7) ro6Var4.f(j);
                if (lx7Var2 != null) {
                    ro6Var4.l(j);
                    mx7Var.E.remove(lx7Var2);
                    wl7 messagesStorage3 = mx7Var.getMessagesStorage();
                    messagesStorage3.a.b(new xk7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    xa7 xa7Var2 = (xa7) arrayList2.get(i3);
                    if (xa7Var2 != null && xa7Var2.N && xa7Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) ro6Var3.f(xa7.B0(xa7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(xa7Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                ro6Var3.l(xa7.B0(xa7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    mx7Var.Z(false);
                    mx7Var.d0();
                    break;
                }
                break;
        }
    }
}
