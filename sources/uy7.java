// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class uy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ uy7(dz7 dz7Var, long j, int i, byte b) {
        this.a = b;
        this.b = dz7Var;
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
        dz7 dz7Var = this.b;
        switch (b) {
            case 0:
                sp6 sp6Var = dz7Var.c;
                ArrayList arrayList = dz7Var.a;
                sp6 sp6Var2 = dz7Var.I;
                cz7 cz7Var = (cz7) sp6Var2.f(j);
                if (cz7Var != null) {
                    HashMap hashMap = cz7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        sp6Var2.l(j);
                        dz7Var.H.remove(cz7Var);
                        cn7 messagesStorage = dz7Var.getMessagesStorage();
                        messagesStorage.a.b(new cm7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            dc7 dc7Var = (dc7) arrayList.get(i);
                            if (dc7Var != null && dc7Var.N && dc7Var.j1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) sp6Var.f(dc7.E0(dc7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(dc7Var.j1());
                                    if (sparseArray.size() <= 0) {
                                        sp6Var.l(dc7.E0(dc7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            dz7Var.Z(false);
                            break;
                        }
                    } else {
                        cn7 messagesStorage2 = dz7Var.getMessagesStorage();
                        messagesStorage2.a.b(new fk7(messagesStorage2, cz7Var, (byte) 15));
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
                sp6 sp6Var3 = dz7Var.c;
                ArrayList arrayList2 = dz7Var.a;
                sp6 sp6Var4 = dz7Var.I;
                cz7 cz7Var2 = (cz7) sp6Var4.f(j);
                if (cz7Var2 != null) {
                    sp6Var4.l(j);
                    dz7Var.H.remove(cz7Var2);
                    cn7 messagesStorage3 = dz7Var.getMessagesStorage();
                    messagesStorage3.a.b(new cm7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    dc7 dc7Var2 = (dc7) arrayList2.get(i3);
                    if (dc7Var2 != null && dc7Var2.N && dc7Var2.j1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) sp6Var3.f(dc7.E0(dc7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(dc7Var2.j1());
                            if (sparseArray2.size() <= 0) {
                                sp6Var3.l(dc7.E0(dc7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    dz7Var.Z(false);
                    dz7Var.d0();
                    break;
                }
                break;
        }
    }
}
