// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ ab7 d;

    public /* synthetic */ ht3(kt3 kt3Var, TLRPC.Document document, ab7 ab7Var, byte b) {
        this.a = b;
        this.b = kt3Var;
        this.c = document;
        this.d = ab7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        TLRPC.Document F0;
        TLRPC.Document F02;
        byte b2 = this.a;
        ab7 ab7Var = this.d;
        TLRPC.Document document = this.c;
        kt3 kt3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = kt3Var.I;
                ArrayList arrayList2 = kt3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        ab7 ab7Var2 = (ab7) arrayList.get(i);
                        if (ab7Var2 == null || (F02 = ab7Var2.F0()) == null || F02.id != document.id) {
                            i++;
                        } else {
                            b = 1;
                        }
                    } else {
                        b = 0;
                    }
                }
                if (b == 0) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        ab7 ab7Var3 = (ab7) arrayList2.get(i2);
                        if (ab7Var3 != null && (F0 = ab7Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, ab7Var);
                                kt3Var.getMessagesStorage().a.b(new ft3(kt3Var, ab7Var, (byte) 2));
                            }
                            kt3Var.getNotificationCenter().k(rv7.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                kt3Var.getNotificationCenter().k(rv7.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = kt3Var.I;
                ArrayList arrayList4 = kt3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((ab7) arrayList4.get(i3)).F0() != null && ((ab7) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, ab7Var);
                                kt3Var.J.put(ab7Var.f1(), ab7Var);
                                p1 p1Var = kt3Var.T;
                                bm.r(p1Var);
                                bm.g3(p1Var, 60000L);
                            } else if (((ab7) arrayList3.get(i4)).F0() == null || ((ab7) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        kt3Var.getNotificationCenter().k(rv7.g5, new Object[0]);
                        kt3Var.getMessagesStorage().a.b(new ft3(kt3Var, ab7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
