// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ gv7(qv7 qv7Var, long j, int i, byte b) {
        this.a = b;
        this.b = qv7Var;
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
        qv7 qv7Var = this.b;
        switch (b) {
            case 0:
                lm6 lm6Var = qv7Var.c;
                ArrayList arrayList = qv7Var.a;
                lm6 lm6Var2 = qv7Var.F;
                pv7 pv7Var = (pv7) lm6Var2.f(j);
                if (pv7Var != null) {
                    HashMap hashMap = pv7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        lm6Var2.l(j);
                        qv7Var.E.remove(pv7Var);
                        ak7 messagesStorage = qv7Var.getMessagesStorage();
                        messagesStorage.a.b(new bj7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            e97 e97Var = (e97) arrayList.get(i);
                            if (e97Var != null && e97Var.N && e97Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) lm6Var.f(e97.B0(e97Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(e97Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        lm6Var.l(e97.B0(e97Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            qv7Var.Z(false);
                            break;
                        }
                    } else {
                        ak7 messagesStorage2 = qv7Var.getMessagesStorage();
                        messagesStorage2.a.b(new fd7(messagesStorage2, pv7Var, (byte) 29));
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
                lm6 lm6Var3 = qv7Var.c;
                ArrayList arrayList2 = qv7Var.a;
                lm6 lm6Var4 = qv7Var.F;
                pv7 pv7Var2 = (pv7) lm6Var4.f(j);
                if (pv7Var2 != null) {
                    lm6Var4.l(j);
                    qv7Var.E.remove(pv7Var2);
                    ak7 messagesStorage3 = qv7Var.getMessagesStorage();
                    messagesStorage3.a.b(new bj7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    e97 e97Var2 = (e97) arrayList2.get(i3);
                    if (e97Var2 != null && e97Var2.N && e97Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) lm6Var3.f(e97.B0(e97Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(e97Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                lm6Var3.l(e97.B0(e97Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    qv7Var.Z(false);
                    qv7Var.d0();
                    break;
                }
                break;
        }
    }
}
