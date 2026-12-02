// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class js3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ t87 d;

    public /* synthetic */ js3(ms3 ms3Var, TLRPC.Document document, t87 t87Var, byte b) {
        this.a = b;
        this.b = ms3Var;
        this.c = document;
        this.d = t87Var;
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
        t87 t87Var = this.d;
        TLRPC.Document document = this.c;
        ms3 ms3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = ms3Var.I;
                ArrayList arrayList2 = ms3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        t87 t87Var2 = (t87) arrayList.get(i);
                        if (t87Var2 == null || (F02 = t87Var2.F0()) == null || F02.id != document.id) {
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
                        t87 t87Var3 = (t87) arrayList2.get(i2);
                        if (t87Var3 != null && (F0 = t87Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, t87Var);
                                ms3Var.getMessagesStorage().a.c(new hs3(ms3Var, t87Var, (byte) 2));
                            }
                            ms3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ms3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ms3Var.I;
                ArrayList arrayList4 = ms3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((t87) arrayList4.get(i3)).F0() != null && ((t87) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, t87Var);
                                ms3Var.J.put(t87Var.e1(), t87Var);
                                p1 p1Var = ms3Var.T;
                                ol.r(p1Var);
                                ol.e3(p1Var, 60000L);
                            } else if (((t87) arrayList3.get(i4)).F0() == null || ((t87) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        ms3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                        ms3Var.getMessagesStorage().a.c(new hs3(ms3Var, t87Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
