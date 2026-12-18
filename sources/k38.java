// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t38 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ k38(t38 t38Var, long j, int i, byte b) {
        this.a = b;
        this.b = t38Var;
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
        t38 t38Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                cu6 cu6Var = t38Var.c;
                ArrayList arrayList = t38Var.a;
                cu6 cu6Var2 = t38Var.I;
                s38 s38Var = (s38) cu6Var2.f(j);
                if (s38Var != null) {
                    HashMap hashMap = s38Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        cu6Var2.l(j);
                        t38Var.H.remove(s38Var);
                        sr7 messagesStorage = t38Var.getMessagesStorage();
                        messagesStorage.a.b(new vq7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            ug7 ug7Var = (ug7) arrayList.get(i);
                            if (ug7Var != null && ug7Var.N && ug7Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) cu6Var.f(ug7.B0(ug7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(ug7Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        cu6Var.l(ug7.B0(ug7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            t38Var.Z(false);
                            break;
                        }
                    } else {
                        sr7 messagesStorage2 = t38Var.getMessagesStorage();
                        messagesStorage2.a.b(new dq7(messagesStorage2, s38Var, (byte) 11));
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
                cu6 cu6Var3 = t38Var.c;
                ArrayList arrayList2 = t38Var.a;
                cu6 cu6Var4 = t38Var.I;
                s38 s38Var2 = (s38) cu6Var4.f(j);
                if (s38Var2 != null) {
                    cu6Var4.l(j);
                    t38Var.H.remove(s38Var2);
                    sr7 messagesStorage3 = t38Var.getMessagesStorage();
                    messagesStorage3.a.b(new vq7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    ug7 ug7Var2 = (ug7) arrayList2.get(i3);
                    if (ug7Var2 != null && ug7Var2.N && ug7Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) cu6Var3.f(ug7.B0(ug7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(ug7Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                cu6Var3.l(ug7.B0(ug7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    t38Var.Z(false);
                    t38Var.d0();
                    break;
                }
                break;
        }
    }
}
