// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ts3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ pa7 d;

    public /* synthetic */ ts3(ws3 ws3Var, TLRPC.Document document, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = ws3Var;
        this.c = document;
        this.d = pa7Var;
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
        pa7 pa7Var = this.d;
        TLRPC.Document document = this.c;
        ws3 ws3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = ws3Var.I;
                ArrayList arrayList2 = ws3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        pa7 pa7Var2 = (pa7) arrayList.get(i);
                        if (pa7Var2 == null || (F02 = pa7Var2.F0()) == null || F02.id != document.id) {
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
                        pa7 pa7Var3 = (pa7) arrayList2.get(i2);
                        if (pa7Var3 != null && (F0 = pa7Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, pa7Var);
                                ws3Var.getMessagesStorage().a.b(new rs3(ws3Var, pa7Var, (byte) 2));
                            }
                            ws3Var.getNotificationCenter().k(dv7.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ws3Var.getNotificationCenter().k(dv7.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ws3Var.I;
                ArrayList arrayList4 = ws3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((pa7) arrayList4.get(i3)).F0() != null && ((pa7) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, pa7Var);
                                ws3Var.J.put(pa7Var.f1(), pa7Var);
                                p1 p1Var = ws3Var.T;
                                bm.r(p1Var);
                                bm.g3(p1Var, 60000L);
                            } else if (((pa7) arrayList3.get(i4)).F0() == null || ((pa7) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        ws3Var.getNotificationCenter().k(dv7.g5, new Object[0]);
                        ws3Var.getMessagesStorage().a.b(new rs3(ws3Var, pa7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
