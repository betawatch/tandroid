// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class lt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ fc7 d;

    public /* synthetic */ lt3(ot3 ot3Var, TLRPC.Document document, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = ot3Var;
        this.c = document;
        this.d = fc7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        TLRPC.Document I0;
        TLRPC.Document I02;
        byte b2 = this.a;
        fc7 fc7Var = this.d;
        TLRPC.Document document = this.c;
        ot3 ot3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = ot3Var.I;
                ArrayList arrayList2 = ot3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        fc7 fc7Var2 = (fc7) arrayList.get(i);
                        if (fc7Var2 == null || (I02 = fc7Var2.I0()) == null || I02.id != document.id) {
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
                        fc7 fc7Var3 = (fc7) arrayList2.get(i2);
                        if (fc7Var3 != null && (I0 = fc7Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, fc7Var);
                                ot3Var.getMessagesStorage().a.b(new jt3(ot3Var, fc7Var, (byte) 2));
                            }
                            ot3Var.getNotificationCenter().k(xw7.j5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ot3Var.getNotificationCenter().k(xw7.j5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ot3Var.I;
                ArrayList arrayList4 = ot3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((fc7) arrayList4.get(i3)).I0() != null && ((fc7) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, fc7Var);
                                ot3Var.J.put(fc7Var.i1(), fc7Var);
                                p1 p1Var = ot3Var.T;
                                bm.r(p1Var);
                                bm.h3(p1Var, 60000L);
                            } else if (((fc7) arrayList3.get(i4)).I0() == null || ((fc7) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        ot3Var.getNotificationCenter().k(xw7.j5, new Object[0]);
                        ot3Var.getMessagesStorage().a.b(new jt3(ot3Var, fc7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
