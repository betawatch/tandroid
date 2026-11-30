// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class sq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ y57 d;

    public /* synthetic */ sq3(vq3 vq3Var, TLRPC.Document document, y57 y57Var, byte b) {
        this.a = b;
        this.b = vq3Var;
        this.c = document;
        this.d = y57Var;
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
        y57 y57Var = this.d;
        TLRPC.Document document = this.c;
        vq3 vq3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = vq3Var.I;
                ArrayList arrayList2 = vq3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        y57 y57Var2 = (y57) arrayList.get(i);
                        if (y57Var2 == null || (F02 = y57Var2.F0()) == null || F02.id != document.id) {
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
                        y57 y57Var3 = (y57) arrayList2.get(i2);
                        if (y57Var3 != null && (F0 = y57Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, y57Var);
                                vq3Var.getMessagesStorage().a.c(new qq3(vq3Var, y57Var, (byte) 2));
                            }
                            vq3Var.getNotificationCenter().k(ep7.e5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                vq3Var.getNotificationCenter().k(ep7.e5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = vq3Var.I;
                ArrayList arrayList4 = vq3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((y57) arrayList4.get(i3)).F0() != null && ((y57) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, y57Var);
                                vq3Var.J.put(y57Var.e1(), y57Var);
                                p1 p1Var = vq3Var.T;
                                gl.r(p1Var);
                                gl.e3(p1Var, 60000L);
                            } else if (((y57) arrayList3.get(i4)).F0() == null || ((y57) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        vq3Var.getNotificationCenter().k(ep7.e5, new Object[0]);
                        vq3Var.getMessagesStorage().a.c(new qq3(vq3Var, y57Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
