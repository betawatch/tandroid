// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ bs7(ls7 ls7Var, long j, int i, byte b) {
        this.a = b;
        this.b = ls7Var;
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
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ik6 ik6Var = ls7Var.c;
                ArrayList arrayList = ls7Var.a;
                ik6 ik6Var2 = ls7Var.F;
                ks7 ks7Var = (ks7) ik6Var2.f(j);
                if (ks7Var != null) {
                    HashMap hashMap = ks7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        ik6Var2.l(j);
                        ls7Var.E.remove(ks7Var);
                        uh7 messagesStorage = ls7Var.getMessagesStorage();
                        messagesStorage.a.c(new wg7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            a77 a77Var = (a77) arrayList.get(i);
                            if (a77Var != null && a77Var.N && a77Var.e1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) ik6Var.f(a77.B0(a77Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(a77Var.e1());
                                    if (sparseArray.size() <= 0) {
                                        ik6Var.l(a77.B0(a77Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            ls7Var.Z(false);
                            break;
                        }
                    } else {
                        uh7 messagesStorage2 = ls7Var.getMessagesStorage();
                        messagesStorage2.a.c(new ya7(messagesStorage2, ks7Var, (byte) 25));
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
                ik6 ik6Var3 = ls7Var.c;
                ArrayList arrayList2 = ls7Var.a;
                ik6 ik6Var4 = ls7Var.F;
                ks7 ks7Var2 = (ks7) ik6Var4.f(j);
                if (ks7Var2 != null) {
                    ik6Var4.l(j);
                    ls7Var.E.remove(ks7Var2);
                    uh7 messagesStorage3 = ls7Var.getMessagesStorage();
                    messagesStorage3.a.c(new wg7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    a77 a77Var2 = (a77) arrayList2.get(i3);
                    if (a77Var2 != null && a77Var2.N && a77Var2.e1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) ik6Var3.f(a77.B0(a77Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(a77Var2.e1());
                            if (sparseArray2.size() <= 0) {
                                ik6Var3.l(a77.B0(a77Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    ls7Var.Z(false);
                    ls7Var.d0();
                    break;
                }
                break;
        }
    }
}
