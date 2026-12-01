// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ a87 d;

    public /* synthetic */ qr3(tr3 tr3Var, TLRPC.Document document, a87 a87Var, byte b) {
        this.a = b;
        this.b = tr3Var;
        this.c = document;
        this.d = a87Var;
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
        a87 a87Var = this.d;
        TLRPC.Document document = this.c;
        tr3 tr3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = tr3Var.I;
                ArrayList arrayList2 = tr3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        a87 a87Var2 = (a87) arrayList.get(i);
                        if (a87Var2 == null || (F02 = a87Var2.F0()) == null || F02.id != document.id) {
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
                        a87 a87Var3 = (a87) arrayList2.get(i2);
                        if (a87Var3 != null && (F0 = a87Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, a87Var);
                                tr3Var.getMessagesStorage().a.c(new or3(tr3Var, a87Var, (byte) 2));
                            }
                            tr3Var.getNotificationCenter().k(nr7.e5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                tr3Var.getNotificationCenter().k(nr7.e5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = tr3Var.I;
                ArrayList arrayList4 = tr3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((a87) arrayList4.get(i3)).F0() != null && ((a87) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, a87Var);
                                tr3Var.J.put(a87Var.e1(), a87Var);
                                p1 p1Var = tr3Var.T;
                                gl.r(p1Var);
                                gl.e3(p1Var, 60000L);
                            } else if (((a87) arrayList3.get(i4)).F0() == null || ((a87) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        tr3Var.getNotificationCenter().k(nr7.e5, new Object[0]);
                        tr3Var.getMessagesStorage().a.c(new or3(tr3Var, a87Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
