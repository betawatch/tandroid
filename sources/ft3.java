// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ft3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ xa7 d;

    public /* synthetic */ ft3(it3 it3Var, TLRPC.Document document, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = it3Var;
        this.c = document;
        this.d = xa7Var;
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
        xa7 xa7Var = this.d;
        TLRPC.Document document = this.c;
        it3 it3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = it3Var.I;
                ArrayList arrayList2 = it3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        xa7 xa7Var2 = (xa7) arrayList.get(i);
                        if (xa7Var2 == null || (F02 = xa7Var2.F0()) == null || F02.id != document.id) {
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
                        xa7 xa7Var3 = (xa7) arrayList2.get(i2);
                        if (xa7Var3 != null && (F0 = xa7Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, xa7Var);
                                it3Var.getMessagesStorage().a.b(new dt3(it3Var, xa7Var, (byte) 2));
                            }
                            it3Var.getNotificationCenter().k(ov7.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                it3Var.getNotificationCenter().k(ov7.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = it3Var.I;
                ArrayList arrayList4 = it3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((xa7) arrayList4.get(i3)).F0() != null && ((xa7) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, xa7Var);
                                it3Var.J.put(xa7Var.f1(), xa7Var);
                                p1 p1Var = it3Var.T;
                                bm.r(p1Var);
                                bm.g3(p1Var, 60000L);
                            } else if (((xa7) arrayList3.get(i4)).F0() == null || ((xa7) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        it3Var.getNotificationCenter().k(ov7.g5, new Object[0]);
                        it3Var.getMessagesStorage().a.b(new dt3(it3Var, xa7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
