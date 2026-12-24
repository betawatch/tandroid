// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class my7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ my7(vy7 vy7Var, long j, int i, byte b) {
        this.a = b;
        this.b = vy7Var;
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
        vy7 vy7Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                kp6 kp6Var = vy7Var.c;
                ArrayList arrayList = vy7Var.a;
                kp6 kp6Var2 = vy7Var.F;
                uy7 uy7Var = (uy7) kp6Var2.f(j);
                if (uy7Var != null) {
                    HashMap hashMap = uy7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        kp6Var2.l(j);
                        vy7Var.E.remove(uy7Var);
                        en7 messagesStorage = vy7Var.getMessagesStorage();
                        messagesStorage.a.b(new gm7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            fc7 fc7Var = (fc7) arrayList.get(i);
                            if (fc7Var != null && fc7Var.N && fc7Var.i1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) kp6Var.f(fc7.E0(fc7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(fc7Var.i1());
                                    if (sparseArray.size() <= 0) {
                                        kp6Var.l(fc7.E0(fc7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            vy7Var.Z(false);
                            break;
                        }
                    } else {
                        en7 messagesStorage2 = vy7Var.getMessagesStorage();
                        messagesStorage2.a.b(new im7(messagesStorage2, uy7Var, (byte) 4));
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
                kp6 kp6Var3 = vy7Var.c;
                ArrayList arrayList2 = vy7Var.a;
                kp6 kp6Var4 = vy7Var.F;
                uy7 uy7Var2 = (uy7) kp6Var4.f(j);
                if (uy7Var2 != null) {
                    kp6Var4.l(j);
                    vy7Var.E.remove(uy7Var2);
                    en7 messagesStorage3 = vy7Var.getMessagesStorage();
                    messagesStorage3.a.b(new gm7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    fc7 fc7Var2 = (fc7) arrayList2.get(i3);
                    if (fc7Var2 != null && fc7Var2.N && fc7Var2.i1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) kp6Var3.f(fc7.E0(fc7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(fc7Var2.i1());
                            if (sparseArray2.size() <= 0) {
                                kp6Var3.l(fc7.E0(fc7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    vy7Var.Z(false);
                    vy7Var.d0();
                    break;
                }
                break;
        }
    }
}
