// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ gx7(px7 px7Var, long j, int i, byte b) {
        this.a = b;
        this.b = px7Var;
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
        px7 px7Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                to6 to6Var = px7Var.c;
                ArrayList arrayList = px7Var.a;
                to6 to6Var2 = px7Var.F;
                ox7 ox7Var = (ox7) to6Var2.f(j);
                if (ox7Var != null) {
                    HashMap hashMap = ox7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        to6Var2.l(j);
                        px7Var.E.remove(ox7Var);
                        zl7 messagesStorage = px7Var.getMessagesStorage();
                        messagesStorage.a.b(new bl7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            ab7 ab7Var = (ab7) arrayList.get(i);
                            if (ab7Var != null && ab7Var.N && ab7Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) to6Var.f(ab7.B0(ab7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(ab7Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        to6Var.l(ab7.B0(ab7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            px7Var.Z(false);
                            break;
                        }
                    } else {
                        zl7 messagesStorage2 = px7Var.getMessagesStorage();
                        messagesStorage2.a.b(new fl7(messagesStorage2, ox7Var, (byte) 2));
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
                to6 to6Var3 = px7Var.c;
                ArrayList arrayList2 = px7Var.a;
                to6 to6Var4 = px7Var.F;
                ox7 ox7Var2 = (ox7) to6Var4.f(j);
                if (ox7Var2 != null) {
                    to6Var4.l(j);
                    px7Var.E.remove(ox7Var2);
                    zl7 messagesStorage3 = px7Var.getMessagesStorage();
                    messagesStorage3.a.b(new bl7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    ab7 ab7Var2 = (ab7) arrayList2.get(i3);
                    if (ab7Var2 != null && ab7Var2.N && ab7Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) to6Var3.f(ab7.B0(ab7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(ab7Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                to6Var3.l(ab7.B0(ab7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    px7Var.Z(false);
                    px7Var.d0();
                    break;
                }
                break;
        }
    }
}
