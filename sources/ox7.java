// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ox7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ox7(xx7 xx7Var, long j, int i, byte b) {
        this.a = b;
        this.b = xx7Var;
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
        xx7 xx7Var = this.b;
        switch (b) {
            case 0:
                xo6 xo6Var = xx7Var.c;
                ArrayList arrayList = xx7Var.a;
                xo6 xo6Var2 = xx7Var.I;
                wx7 wx7Var = (wx7) xo6Var2.f(j);
                if (wx7Var != null) {
                    HashMap hashMap = wx7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        xo6Var2.l(j);
                        xx7Var.H.remove(wx7Var);
                        xl7 messagesStorage = xx7Var.getMessagesStorage();
                        messagesStorage.a.b(new wk7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            xa7 xa7Var = (xa7) arrayList.get(i);
                            if (xa7Var != null && xa7Var.N && xa7Var.j1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(xa7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(xa7Var.j1());
                                    if (sparseArray.size() <= 0) {
                                        xo6Var.l(xa7.E0(xa7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            xx7Var.Z(false);
                            break;
                        }
                    } else {
                        xl7 messagesStorage2 = xx7Var.getMessagesStorage();
                        messagesStorage2.a.b(new yj7(messagesStorage2, wx7Var, (byte) 12));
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
                xo6 xo6Var3 = xx7Var.c;
                ArrayList arrayList2 = xx7Var.a;
                xo6 xo6Var4 = xx7Var.I;
                wx7 wx7Var2 = (wx7) xo6Var4.f(j);
                if (wx7Var2 != null) {
                    xo6Var4.l(j);
                    xx7Var.H.remove(wx7Var2);
                    xl7 messagesStorage3 = xx7Var.getMessagesStorage();
                    messagesStorage3.a.b(new wk7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    xa7 xa7Var2 = (xa7) arrayList2.get(i3);
                    if (xa7Var2 != null && xa7Var2.N && xa7Var2.j1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) xo6Var3.f(xa7.E0(xa7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(xa7Var2.j1());
                            if (sparseArray2.size() <= 0) {
                                xo6Var3.l(xa7.E0(xa7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    xx7Var.Z(false);
                    xx7Var.d0();
                    break;
                }
                break;
        }
    }
}
