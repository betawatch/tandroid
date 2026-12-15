// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class it3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ bb7 d;

    public /* synthetic */ it3(lt3 lt3Var, TLRPC.Document document, bb7 bb7Var, byte b) {
        this.a = b;
        this.b = lt3Var;
        this.c = document;
        this.d = bb7Var;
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
        bb7 bb7Var = this.d;
        TLRPC.Document document = this.c;
        lt3 lt3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = lt3Var.I;
                ArrayList arrayList2 = lt3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        bb7 bb7Var2 = (bb7) arrayList.get(i);
                        if (bb7Var2 == null || (F02 = bb7Var2.F0()) == null || F02.id != document.id) {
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
                        bb7 bb7Var3 = (bb7) arrayList2.get(i2);
                        if (bb7Var3 != null && (F0 = bb7Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, bb7Var);
                                lt3Var.getMessagesStorage().a.b(new gt3(lt3Var, bb7Var, (byte) 2));
                            }
                            lt3Var.getNotificationCenter().k(sv7.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                lt3Var.getNotificationCenter().k(sv7.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = lt3Var.I;
                ArrayList arrayList4 = lt3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((bb7) arrayList4.get(i3)).F0() != null && ((bb7) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, bb7Var);
                                lt3Var.J.put(bb7Var.f1(), bb7Var);
                                p1 p1Var = lt3Var.T;
                                bm.r(p1Var);
                                bm.g3(p1Var, 60000L);
                            } else if (((bb7) arrayList3.get(i4)).F0() == null || ((bb7) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        lt3Var.getNotificationCenter().k(sv7.g5, new Object[0]);
                        lt3Var.getMessagesStorage().a.b(new gt3(lt3Var, bb7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
