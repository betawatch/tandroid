// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class js3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ s87 d;

    public /* synthetic */ js3(ms3 ms3Var, TLRPC.Document document, s87 s87Var, byte b) {
        this.a = b;
        this.b = ms3Var;
        this.c = document;
        this.d = s87Var;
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
        s87 s87Var = this.d;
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
                        s87 s87Var2 = (s87) arrayList.get(i);
                        if (s87Var2 == null || (F02 = s87Var2.F0()) == null || F02.id != document.id) {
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
                        s87 s87Var3 = (s87) arrayList2.get(i2);
                        if (s87Var3 != null && (F0 = s87Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, s87Var);
                                ms3Var.getMessagesStorage().a.c(new hs3(ms3Var, s87Var, (byte) 2));
                            }
                            ms3Var.getNotificationCenter().k(ds7.e5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ms3Var.getNotificationCenter().k(ds7.e5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ms3Var.I;
                ArrayList arrayList4 = ms3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((s87) arrayList4.get(i3)).F0() != null && ((s87) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, s87Var);
                                ms3Var.J.put(s87Var.e1(), s87Var);
                                p1 p1Var = ms3Var.T;
                                ol.r(p1Var);
                                ol.e3(p1Var, 60000L);
                            } else if (((s87) arrayList3.get(i4)).F0() == null || ((s87) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        ms3Var.getNotificationCenter().k(ds7.e5, new Object[0]);
                        ms3Var.getMessagesStorage().a.c(new hs3(ms3Var, s87Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
