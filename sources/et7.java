// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class et7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ et7(ot7 ot7Var, long j, int i, byte b) {
        this.a = b;
        this.b = ot7Var;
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
        ot7 ot7Var = this.b;
        switch (b) {
            case 0:
                gl6 gl6Var = ot7Var.c;
                ArrayList arrayList = ot7Var.a;
                gl6 gl6Var2 = ot7Var.F;
                nt7 nt7Var = (nt7) gl6Var2.f(j);
                if (nt7Var != null) {
                    HashMap hashMap = nt7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        gl6Var2.l(j);
                        ot7Var.E.remove(nt7Var);
                        vi7 messagesStorage = ot7Var.getMessagesStorage();
                        messagesStorage.a.c(new xh7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            a87 a87Var = (a87) arrayList.get(i);
                            if (a87Var != null && a87Var.N && a87Var.e1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) gl6Var.f(a87.B0(a87Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(a87Var.e1());
                                    if (sparseArray.size() <= 0) {
                                        gl6Var.l(a87.B0(a87Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            ot7Var.Z(false);
                            break;
                        }
                    } else {
                        vi7 messagesStorage2 = ot7Var.getMessagesStorage();
                        messagesStorage2.a.c(new dc7(messagesStorage2, nt7Var, (byte) 24));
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
                gl6 gl6Var3 = ot7Var.c;
                ArrayList arrayList2 = ot7Var.a;
                gl6 gl6Var4 = ot7Var.F;
                nt7 nt7Var2 = (nt7) gl6Var4.f(j);
                if (nt7Var2 != null) {
                    gl6Var4.l(j);
                    ot7Var.E.remove(nt7Var2);
                    vi7 messagesStorage3 = ot7Var.getMessagesStorage();
                    messagesStorage3.a.c(new xh7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    a87 a87Var2 = (a87) arrayList2.get(i3);
                    if (a87Var2 != null && a87Var2.N && a87Var2.e1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) gl6Var3.f(a87.B0(a87Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(a87Var2.e1());
                            if (sparseArray2.size() <= 0) {
                                gl6Var3.l(a87.B0(a87Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    ot7Var.Z(false);
                    ot7Var.d0();
                    break;
                }
                break;
        }
    }
}
