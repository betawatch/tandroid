// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class t48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c58 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ t48(c58 c58Var, long j, int i, byte b) {
        this.a = b;
        this.b = c58Var;
        this.c = j;
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        boolean z2;
        byte b = this.a;
        int i2 = this.d;
        long j = this.c;
        c58 c58Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                fv6 fv6Var = c58Var.c;
                ArrayList arrayList = c58Var.a;
                fv6 fv6Var2 = c58Var.I;
                b58 b58Var = (b58) fv6Var2.f(j);
                if (b58Var != null) {
                    HashMap hashMap = b58Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        fv6Var2.l(j);
                        c58Var.H.remove(b58Var);
                        at7 messagesStorage = c58Var.getMessagesStorage();
                        messagesStorage.a.b(new bs7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            vh7 vh7Var = (vh7) arrayList.get(i);
                            if (vh7Var != null && vh7Var.N && vh7Var.i1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) fv6Var.f(vh7.E0(vh7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(vh7Var.i1());
                                    if (sparseArray.size() <= 0) {
                                        fv6Var.l(vh7.E0(vh7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            c58Var.Z(false);
                            break;
                        }
                    } else {
                        at7 messagesStorage2 = c58Var.getMessagesStorage();
                        messagesStorage2.a.b(new vq7(messagesStorage2, b58Var, (byte) 13));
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
                fv6 fv6Var3 = c58Var.c;
                ArrayList arrayList2 = c58Var.a;
                fv6 fv6Var4 = c58Var.I;
                b58 b58Var2 = (b58) fv6Var4.f(j);
                if (b58Var2 != null) {
                    fv6Var4.l(j);
                    c58Var.H.remove(b58Var2);
                    at7 messagesStorage3 = c58Var.getMessagesStorage();
                    messagesStorage3.a.b(new bs7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    vh7 vh7Var2 = (vh7) arrayList2.get(i3);
                    if (vh7Var2 != null && vh7Var2.N && vh7Var2.i1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) fv6Var3.f(vh7.E0(vh7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(vh7Var2.i1());
                            if (sparseArray2.size() <= 0) {
                                fv6Var3.l(vh7.E0(vh7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    c58Var.Z(false);
                    c58Var.d0();
                    break;
                }
                break;
        }
    }
}
