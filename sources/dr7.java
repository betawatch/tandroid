// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class dr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ dr7(nr7 nr7Var, long j, int i, byte b) {
        this.a = b;
        this.b = nr7Var;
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
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
                zj6 zj6Var = nr7Var.c;
                ArrayList arrayList = nr7Var.a;
                zj6 zj6Var2 = nr7Var.F;
                mr7 mr7Var = (mr7) zj6Var2.f(j);
                if (mr7Var != null) {
                    HashMap hashMap = mr7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        zj6Var2.l(j);
                        nr7Var.E.remove(mr7Var);
                        nh7 messagesStorage = nr7Var.getMessagesStorage();
                        messagesStorage.a.c(new pg7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            s67 s67Var = (s67) arrayList.get(i);
                            if (s67Var != null && s67Var.N && s67Var.e1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) zj6Var.f(s67.B0(s67Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(s67Var.e1());
                                    if (sparseArray.size() <= 0) {
                                        zj6Var.l(s67.B0(s67Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            nr7Var.Z(false);
                            break;
                        }
                    } else {
                        nh7 messagesStorage2 = nr7Var.getMessagesStorage();
                        messagesStorage2.a.c(new sa7(messagesStorage2, mr7Var, (byte) 25));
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
                zj6 zj6Var3 = nr7Var.c;
                ArrayList arrayList2 = nr7Var.a;
                zj6 zj6Var4 = nr7Var.F;
                mr7 mr7Var2 = (mr7) zj6Var4.f(j);
                if (mr7Var2 != null) {
                    zj6Var4.l(j);
                    nr7Var.E.remove(mr7Var2);
                    nh7 messagesStorage3 = nr7Var.getMessagesStorage();
                    messagesStorage3.a.c(new pg7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    s67 s67Var2 = (s67) arrayList2.get(i3);
                    if (s67Var2 != null && s67Var2.N && s67Var2.e1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) zj6Var3.f(s67.B0(s67Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(s67Var2.e1());
                            if (sparseArray2.size() <= 0) {
                                zj6Var3.l(s67.B0(s67Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    nr7Var.Z(false);
                    nr7Var.d0();
                    break;
                }
                break;
        }
    }
}
