// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ hx7(qx7 qx7Var, long j, int i, byte b) {
        this.a = b;
        this.b = qx7Var;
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
        int i2 = this.d;
        long j = this.c;
        qx7 qx7Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                uo6 uo6Var = qx7Var.c;
                ArrayList arrayList = qx7Var.a;
                uo6 uo6Var2 = qx7Var.F;
                px7 px7Var = (px7) uo6Var2.f(j);
                if (px7Var != null) {
                    HashMap hashMap = px7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        uo6Var2.l(j);
                        qx7Var.E.remove(px7Var);
                        am7 messagesStorage = qx7Var.getMessagesStorage();
                        messagesStorage.a.b(new cl7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            bb7 bb7Var = (bb7) arrayList.get(i);
                            if (bb7Var != null && bb7Var.N && bb7Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) uo6Var.f(bb7.B0(bb7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(bb7Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        uo6Var.l(bb7.B0(bb7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            qx7Var.Z(false);
                            break;
                        }
                    } else {
                        am7 messagesStorage2 = qx7Var.getMessagesStorage();
                        messagesStorage2.a.b(new gl7(messagesStorage2, px7Var, (byte) 2));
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
                uo6 uo6Var3 = qx7Var.c;
                ArrayList arrayList2 = qx7Var.a;
                uo6 uo6Var4 = qx7Var.F;
                px7 px7Var2 = (px7) uo6Var4.f(j);
                if (px7Var2 != null) {
                    uo6Var4.l(j);
                    qx7Var.E.remove(px7Var2);
                    am7 messagesStorage3 = qx7Var.getMessagesStorage();
                    messagesStorage3.a.b(new cl7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    bb7 bb7Var2 = (bb7) arrayList2.get(i3);
                    if (bb7Var2 != null && bb7Var2.N && bb7Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) uo6Var3.f(bb7.B0(bb7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(bb7Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                uo6Var3.l(bb7.B0(bb7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    qx7Var.Z(false);
                    qx7Var.d0();
                    break;
                }
                break;
        }
    }
}
