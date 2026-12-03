// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ut7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ut7(eu7 eu7Var, long j, int i, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = j;
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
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
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = eu7Var.c;
                ArrayList arrayList = eu7Var.a;
                zl6 zl6Var2 = eu7Var.F;
                du7 du7Var = (du7) zl6Var2.f(j);
                if (du7Var != null) {
                    HashMap hashMap = du7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        zl6Var2.l(j);
                        eu7Var.E.remove(du7Var);
                        oj7 messagesStorage = eu7Var.getMessagesStorage();
                        messagesStorage.a.c(new qi7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            s87 s87Var = (s87) arrayList.get(i);
                            if (s87Var != null && s87Var.N && s87Var.e1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) zl6Var.f(s87.B0(s87Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(s87Var.e1());
                                    if (sparseArray.size() <= 0) {
                                        zl6Var.l(s87.B0(s87Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            eu7Var.Z(false);
                            break;
                        }
                    } else {
                        oj7 messagesStorage2 = eu7Var.getMessagesStorage();
                        messagesStorage2.a.c(new vc7(messagesStorage2, du7Var, (byte) 25));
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
                zl6 zl6Var3 = eu7Var.c;
                ArrayList arrayList2 = eu7Var.a;
                zl6 zl6Var4 = eu7Var.F;
                du7 du7Var2 = (du7) zl6Var4.f(j);
                if (du7Var2 != null) {
                    zl6Var4.l(j);
                    eu7Var.E.remove(du7Var2);
                    oj7 messagesStorage3 = eu7Var.getMessagesStorage();
                    messagesStorage3.a.c(new qi7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    s87 s87Var2 = (s87) arrayList2.get(i3);
                    if (s87Var2 != null && s87Var2.N && s87Var2.e1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) zl6Var3.f(s87.B0(s87Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(s87Var2.e1());
                            if (sparseArray2.size() <= 0) {
                                zl6Var3.l(s87.B0(s87Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    eu7Var.Z(false);
                    eu7Var.d0();
                    break;
                }
                break;
        }
    }
}
