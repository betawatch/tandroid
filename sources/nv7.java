// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class nv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ nv7(xv7 xv7Var, long j, int i, byte b) {
        this.a = b;
        this.b = xv7Var;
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
        xv7 xv7Var = this.b;
        switch (b) {
            case 0:
                qm6 qm6Var = xv7Var.c;
                ArrayList arrayList = xv7Var.a;
                qm6 qm6Var2 = xv7Var.F;
                wv7 wv7Var = (wv7) qm6Var2.f(j);
                if (wv7Var != null) {
                    HashMap hashMap = wv7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        qm6Var2.l(j);
                        xv7Var.E.remove(wv7Var);
                        gk7 messagesStorage = xv7Var.getMessagesStorage();
                        messagesStorage.a.b(new hj7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            k97 k97Var = (k97) arrayList.get(i);
                            if (k97Var != null && k97Var.N && k97Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) qm6Var.f(k97.B0(k97Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(k97Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        qm6Var.l(k97.B0(k97Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            xv7Var.Z(false);
                            break;
                        }
                    } else {
                        gk7 messagesStorage2 = xv7Var.getMessagesStorage();
                        messagesStorage2.a.b(new od7(messagesStorage2, wv7Var, (byte) 29));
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
                qm6 qm6Var3 = xv7Var.c;
                ArrayList arrayList2 = xv7Var.a;
                qm6 qm6Var4 = xv7Var.F;
                wv7 wv7Var2 = (wv7) qm6Var4.f(j);
                if (wv7Var2 != null) {
                    qm6Var4.l(j);
                    xv7Var.E.remove(wv7Var2);
                    gk7 messagesStorage3 = xv7Var.getMessagesStorage();
                    messagesStorage3.a.b(new hj7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    k97 k97Var2 = (k97) arrayList2.get(i3);
                    if (k97Var2 != null && k97Var2.N && k97Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) qm6Var3.f(k97.B0(k97Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(k97Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                qm6Var3.l(k97.B0(k97Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    xv7Var.Z(false);
                    xv7Var.d0();
                    break;
                }
                break;
        }
    }
}
