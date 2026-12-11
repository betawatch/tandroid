// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class rs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ ca7 d;

    public /* synthetic */ rs3(us3 us3Var, TLRPC.Document document, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = us3Var;
        this.c = document;
        this.d = ca7Var;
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
        ca7 ca7Var = this.d;
        TLRPC.Document document = this.c;
        us3 us3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = us3Var.I;
                ArrayList arrayList2 = us3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        ca7 ca7Var2 = (ca7) arrayList.get(i);
                        if (ca7Var2 == null || (F02 = ca7Var2.F0()) == null || F02.id != document.id) {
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
                        ca7 ca7Var3 = (ca7) arrayList2.get(i2);
                        if (ca7Var3 != null && (F0 = ca7Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, ca7Var);
                                us3Var.getMessagesStorage().a.b(new ps3(us3Var, ca7Var, (byte) 2));
                            }
                            us3Var.getNotificationCenter().k(ru7.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                us3Var.getNotificationCenter().k(ru7.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = us3Var.I;
                ArrayList arrayList4 = us3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((ca7) arrayList4.get(i3)).F0() != null && ((ca7) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, ca7Var);
                                us3Var.J.put(ca7Var.f1(), ca7Var);
                                p1 p1Var = us3Var.T;
                                am.r(p1Var);
                                am.g3(p1Var, 60000L);
                            } else if (((ca7) arrayList3.get(i4)).F0() == null || ((ca7) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        us3Var.getNotificationCenter().k(ru7.g5, new Object[0]);
                        us3Var.getMessagesStorage().a.b(new ps3(us3Var, ca7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
