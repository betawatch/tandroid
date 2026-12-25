// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class k48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t48 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ k48(t48 t48Var, long j, int i, byte b) {
        this.a = b;
        this.b = t48Var;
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
        t48 t48Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                jv6 jv6Var = t48Var.c;
                ArrayList arrayList = t48Var.a;
                jv6 jv6Var2 = t48Var.I;
                s48 s48Var = (s48) jv6Var2.f(j);
                if (s48Var != null) {
                    HashMap hashMap = s48Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        jv6Var2.l(j);
                        t48Var.H.remove(s48Var);
                        qs7 messagesStorage = t48Var.getMessagesStorage();
                        messagesStorage.a.b(new tr7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            qh7 qh7Var = (qh7) arrayList.get(i);
                            if (qh7Var != null && qh7Var.N && qh7Var.i1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) jv6Var.f(qh7.E0(qh7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(qh7Var.i1());
                                    if (sparseArray.size() <= 0) {
                                        jv6Var.l(qh7.E0(qh7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            t48Var.Z(false);
                            break;
                        }
                    } else {
                        qs7 messagesStorage2 = t48Var.getMessagesStorage();
                        messagesStorage2.a.b(new wq7(messagesStorage2, s48Var, (byte) 12));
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
                jv6 jv6Var3 = t48Var.c;
                ArrayList arrayList2 = t48Var.a;
                jv6 jv6Var4 = t48Var.I;
                s48 s48Var2 = (s48) jv6Var4.f(j);
                if (s48Var2 != null) {
                    jv6Var4.l(j);
                    t48Var.H.remove(s48Var2);
                    qs7 messagesStorage3 = t48Var.getMessagesStorage();
                    messagesStorage3.a.b(new tr7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    qh7 qh7Var2 = (qh7) arrayList2.get(i3);
                    if (qh7Var2 != null && qh7Var2.N && qh7Var2.i1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) jv6Var3.f(qh7.E0(qh7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(qh7Var2.i1());
                            if (sparseArray2.size() <= 0) {
                                jv6Var3.l(qh7.E0(qh7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    t48Var.Z(false);
                    t48Var.d0();
                    break;
                }
                break;
        }
    }
}
