// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class f48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ f48(o48 o48Var, long j, int i, byte b) {
        this.a = b;
        this.b = o48Var;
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
        o48 o48Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                dv6 dv6Var = o48Var.c;
                ArrayList arrayList = o48Var.a;
                dv6 dv6Var2 = o48Var.I;
                n48 n48Var = (n48) dv6Var2.f(j);
                if (n48Var != null) {
                    HashMap hashMap = n48Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        dv6Var2.l(j);
                        o48Var.H.remove(n48Var);
                        ms7 messagesStorage = o48Var.getMessagesStorage();
                        messagesStorage.a.b(new nr7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            hh7 hh7Var = (hh7) arrayList.get(i);
                            if (hh7Var != null && hh7Var.N && hh7Var.i1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) dv6Var.f(hh7.E0(hh7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(hh7Var.i1());
                                    if (sparseArray.size() <= 0) {
                                        dv6Var.l(hh7.E0(hh7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            o48Var.Z(false);
                            break;
                        }
                    } else {
                        ms7 messagesStorage2 = o48Var.getMessagesStorage();
                        messagesStorage2.a.b(new qq7(messagesStorage2, n48Var, (byte) 12));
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
                dv6 dv6Var3 = o48Var.c;
                ArrayList arrayList2 = o48Var.a;
                dv6 dv6Var4 = o48Var.I;
                n48 n48Var2 = (n48) dv6Var4.f(j);
                if (n48Var2 != null) {
                    dv6Var4.l(j);
                    o48Var.H.remove(n48Var2);
                    ms7 messagesStorage3 = o48Var.getMessagesStorage();
                    messagesStorage3.a.b(new nr7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    hh7 hh7Var2 = (hh7) arrayList2.get(i3);
                    if (hh7Var2 != null && hh7Var2.N && hh7Var2.i1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) dv6Var3.f(hh7.E0(hh7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(hh7Var2.i1());
                            if (sparseArray2.size() <= 0) {
                                dv6Var3.l(hh7.E0(hh7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    o48Var.Z(false);
                    o48Var.d0();
                    break;
                }
                break;
        }
    }
}
