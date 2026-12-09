// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class sw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ sw7(cx7 cx7Var, long j, int i, byte b) {
        this.a = b;
        this.b = cx7Var;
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
        cx7 cx7Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                wn6 wn6Var = cx7Var.c;
                ArrayList arrayList = cx7Var.a;
                wn6 wn6Var2 = cx7Var.F;
                bx7 bx7Var = (bx7) wn6Var2.f(j);
                if (bx7Var != null) {
                    HashMap hashMap = bx7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        wn6Var2.l(j);
                        cx7Var.E.remove(bx7Var);
                        ml7 messagesStorage = cx7Var.getMessagesStorage();
                        messagesStorage.a.b(new nk7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            pa7 pa7Var = (pa7) arrayList.get(i);
                            if (pa7Var != null && pa7Var.N && pa7Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) wn6Var.f(pa7.B0(pa7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(pa7Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        wn6Var.l(pa7.B0(pa7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            cx7Var.Z(false);
                            break;
                        }
                    } else {
                        ml7 messagesStorage2 = cx7Var.getMessagesStorage();
                        messagesStorage2.a.b(new sk7(messagesStorage2, bx7Var, b2));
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
                wn6 wn6Var3 = cx7Var.c;
                ArrayList arrayList2 = cx7Var.a;
                wn6 wn6Var4 = cx7Var.F;
                bx7 bx7Var2 = (bx7) wn6Var4.f(j);
                if (bx7Var2 != null) {
                    wn6Var4.l(j);
                    cx7Var.E.remove(bx7Var2);
                    ml7 messagesStorage3 = cx7Var.getMessagesStorage();
                    messagesStorage3.a.b(new nk7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    pa7 pa7Var2 = (pa7) arrayList2.get(i3);
                    if (pa7Var2 != null && pa7Var2.N && pa7Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) wn6Var3.f(pa7.B0(pa7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(pa7Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                wn6Var3.l(pa7.B0(pa7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    cx7Var.Z(false);
                    cx7Var.d0();
                    break;
                }
                break;
        }
    }
}
