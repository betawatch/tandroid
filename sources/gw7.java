// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class gw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ gw7(pw7 pw7Var, long j, int i, byte b) {
        this.a = b;
        this.b = pw7Var;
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
        pw7 pw7Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                vn6 vn6Var = pw7Var.c;
                ArrayList arrayList = pw7Var.a;
                vn6 vn6Var2 = pw7Var.F;
                ow7 ow7Var = (ow7) vn6Var2.f(j);
                if (ow7Var != null) {
                    HashMap hashMap = ow7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        vn6Var2.l(j);
                        pw7Var.E.remove(ow7Var);
                        zk7 messagesStorage = pw7Var.getMessagesStorage();
                        messagesStorage.a.b(new ak7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            ca7 ca7Var = (ca7) arrayList.get(i);
                            if (ca7Var != null && ca7Var.N && ca7Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) vn6Var.f(ca7.B0(ca7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(ca7Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        vn6Var.l(ca7.B0(ca7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            pw7Var.Z(false);
                            break;
                        }
                    } else {
                        zk7 messagesStorage2 = pw7Var.getMessagesStorage();
                        messagesStorage2.a.b(new fk7(messagesStorage2, ow7Var, b2));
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
                vn6 vn6Var3 = pw7Var.c;
                ArrayList arrayList2 = pw7Var.a;
                vn6 vn6Var4 = pw7Var.F;
                ow7 ow7Var2 = (ow7) vn6Var4.f(j);
                if (ow7Var2 != null) {
                    vn6Var4.l(j);
                    pw7Var.E.remove(ow7Var2);
                    zk7 messagesStorage3 = pw7Var.getMessagesStorage();
                    messagesStorage3.a.b(new ak7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    ca7 ca7Var2 = (ca7) arrayList2.get(i3);
                    if (ca7Var2 != null && ca7Var2.N && ca7Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) vn6Var3.f(ca7.B0(ca7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(ca7Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                vn6Var3.l(ca7.B0(ca7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    pw7Var.Z(false);
                    pw7Var.d0();
                    break;
                }
                break;
        }
    }
}
