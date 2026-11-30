// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ tq7(dr7 dr7Var, long j, int i, byte b) {
        this.a = b;
        this.b = dr7Var;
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
        dr7 dr7Var = this.b;
        switch (b) {
            case 0:
                ej6 ej6Var = dr7Var.c;
                ArrayList arrayList = dr7Var.a;
                ej6 ej6Var2 = dr7Var.F;
                cr7 cr7Var = (cr7) ej6Var2.f(j);
                if (cr7Var != null) {
                    HashMap hashMap = cr7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        ej6Var2.l(j);
                        dr7Var.E.remove(cr7Var);
                        rg7 messagesStorage = dr7Var.getMessagesStorage();
                        messagesStorage.a.c(new tf7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            y57 y57Var = (y57) arrayList.get(i);
                            if (y57Var != null && y57Var.N && y57Var.e1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) ej6Var.f(y57.B0(y57Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(y57Var.e1());
                                    if (sparseArray.size() <= 0) {
                                        ej6Var.l(y57.B0(y57Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            dr7Var.Z(false);
                            break;
                        }
                    } else {
                        rg7 messagesStorage2 = dr7Var.getMessagesStorage();
                        messagesStorage2.a.c(new aa7(messagesStorage2, cr7Var, (byte) 24));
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
                ej6 ej6Var3 = dr7Var.c;
                ArrayList arrayList2 = dr7Var.a;
                ej6 ej6Var4 = dr7Var.F;
                cr7 cr7Var2 = (cr7) ej6Var4.f(j);
                if (cr7Var2 != null) {
                    ej6Var4.l(j);
                    dr7Var.E.remove(cr7Var2);
                    rg7 messagesStorage3 = dr7Var.getMessagesStorage();
                    messagesStorage3.a.c(new tf7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    y57 y57Var2 = (y57) arrayList2.get(i3);
                    if (y57Var2 != null && y57Var2.N && y57Var2.e1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) ej6Var3.f(y57.B0(y57Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(y57Var2.e1());
                            if (sparseArray2.size() <= 0) {
                                ej6Var3.l(y57.B0(y57Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    dr7Var.Z(false);
                    dr7Var.d0();
                    break;
                }
                break;
        }
    }
}
