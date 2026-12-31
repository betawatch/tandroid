// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ mu7(vu7 vu7Var, long j, int i, byte b) {
        this.a = b;
        this.b = vu7Var;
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
        vu7 vu7Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                bm6 bm6Var = vu7Var.c;
                ArrayList arrayList = vu7Var.a;
                bm6 bm6Var2 = vu7Var.I;
                uu7 uu7Var = (uu7) bm6Var2.f(j);
                if (uu7Var != null) {
                    HashMap hashMap = uu7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        bm6Var2.l(j);
                        vu7Var.H.remove(uu7Var);
                        wi7 messagesStorage = vu7Var.getMessagesStorage();
                        messagesStorage.a.b(new yh7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            z77 z77Var = (z77) arrayList.get(i);
                            if (z77Var != null && z77Var.N && z77Var.j1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) bm6Var.f(z77.E0(z77Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(z77Var.j1());
                                    if (sparseArray.size() <= 0) {
                                        bm6Var.l(z77.E0(z77Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            vu7Var.c0(false);
                            break;
                        }
                    } else {
                        wi7 messagesStorage2 = vu7Var.getMessagesStorage();
                        messagesStorage2.a.b(new zf7(messagesStorage2, uu7Var, (byte) 15));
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
                bm6 bm6Var3 = vu7Var.c;
                ArrayList arrayList2 = vu7Var.a;
                bm6 bm6Var4 = vu7Var.I;
                uu7 uu7Var2 = (uu7) bm6Var4.f(j);
                if (uu7Var2 != null) {
                    bm6Var4.l(j);
                    vu7Var.H.remove(uu7Var2);
                    wi7 messagesStorage3 = vu7Var.getMessagesStorage();
                    messagesStorage3.a.b(new yh7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    z77 z77Var2 = (z77) arrayList2.get(i3);
                    if (z77Var2 != null && z77Var2.N && z77Var2.j1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) bm6Var3.f(z77.E0(z77Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(z77Var2.j1());
                            if (sparseArray2.size() <= 0) {
                                bm6Var3.l(z77.E0(z77Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    vu7Var.c0(false);
                    vu7Var.h0();
                    break;
                }
                break;
        }
    }
}
