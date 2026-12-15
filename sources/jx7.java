// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class jx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ jx7(sx7 sx7Var, long j, int i, byte b) {
        this.a = b;
        this.b = sx7Var;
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
        sx7 sx7Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                wo6 wo6Var = sx7Var.c;
                ArrayList arrayList = sx7Var.a;
                wo6 wo6Var2 = sx7Var.F;
                rx7 rx7Var = (rx7) wo6Var2.f(j);
                if (rx7Var != null) {
                    HashMap hashMap = rx7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        wo6Var2.l(j);
                        sx7Var.E.remove(rx7Var);
                        cm7 messagesStorage = sx7Var.getMessagesStorage();
                        messagesStorage.a.b(new el7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            db7 db7Var = (db7) arrayList.get(i);
                            if (db7Var != null && db7Var.N && db7Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) wo6Var.f(db7.B0(db7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(db7Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        wo6Var.l(db7.B0(db7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            sx7Var.Z(false);
                            break;
                        }
                    } else {
                        cm7 messagesStorage2 = sx7Var.getMessagesStorage();
                        messagesStorage2.a.b(new il7(messagesStorage2, rx7Var, (byte) 2));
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
                wo6 wo6Var3 = sx7Var.c;
                ArrayList arrayList2 = sx7Var.a;
                wo6 wo6Var4 = sx7Var.F;
                rx7 rx7Var2 = (rx7) wo6Var4.f(j);
                if (rx7Var2 != null) {
                    wo6Var4.l(j);
                    sx7Var.E.remove(rx7Var2);
                    cm7 messagesStorage3 = sx7Var.getMessagesStorage();
                    messagesStorage3.a.b(new el7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    db7 db7Var2 = (db7) arrayList2.get(i3);
                    if (db7Var2 != null && db7Var2.N && db7Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) wo6Var3.f(db7.B0(db7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(db7Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                wo6Var3.l(db7.B0(db7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    sx7Var.Z(false);
                    sx7Var.d0();
                    break;
                }
                break;
        }
    }
}
