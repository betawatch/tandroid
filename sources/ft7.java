// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ft7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ft7(pt7 pt7Var, long j, int i, byte b) {
        this.a = b;
        this.b = pt7Var;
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
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                fl6 fl6Var = pt7Var.c;
                ArrayList arrayList = pt7Var.a;
                fl6 fl6Var2 = pt7Var.F;
                ot7 ot7Var = (ot7) fl6Var2.f(j);
                if (ot7Var != null) {
                    HashMap hashMap = ot7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        fl6Var2.l(j);
                        pt7Var.E.remove(ot7Var);
                        vi7 messagesStorage = pt7Var.getMessagesStorage();
                        messagesStorage.a.c(new wh7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            z77 z77Var = (z77) arrayList.get(i);
                            if (z77Var != null && z77Var.N && z77Var.e1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) fl6Var.f(z77.B0(z77Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(z77Var.e1());
                                    if (sparseArray.size() <= 0) {
                                        fl6Var.l(z77.B0(z77Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            pt7Var.Z(false);
                            break;
                        }
                    } else {
                        vi7 messagesStorage2 = pt7Var.getMessagesStorage();
                        messagesStorage2.a.c(new dc7(messagesStorage2, ot7Var, (byte) 25));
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
                fl6 fl6Var3 = pt7Var.c;
                ArrayList arrayList2 = pt7Var.a;
                fl6 fl6Var4 = pt7Var.F;
                ot7 ot7Var2 = (ot7) fl6Var4.f(j);
                if (ot7Var2 != null) {
                    fl6Var4.l(j);
                    pt7Var.E.remove(ot7Var2);
                    vi7 messagesStorage3 = pt7Var.getMessagesStorage();
                    messagesStorage3.a.c(new wh7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    z77 z77Var2 = (z77) arrayList2.get(i3);
                    if (z77Var2 != null && z77Var2.N && z77Var2.e1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) fl6Var3.f(z77.B0(z77Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(z77Var2.e1());
                            if (sparseArray2.size() <= 0) {
                                fl6Var3.l(z77.B0(z77Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    pt7Var.Z(false);
                    pt7Var.d0();
                    break;
                }
                break;
        }
    }
}
