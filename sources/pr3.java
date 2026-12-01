// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class pr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ z77 d;

    public /* synthetic */ pr3(sr3 sr3Var, TLRPC.Document document, z77 z77Var, byte b) {
        this.a = b;
        this.b = sr3Var;
        this.c = document;
        this.d = z77Var;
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
        z77 z77Var = this.d;
        TLRPC.Document document = this.c;
        sr3 sr3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = sr3Var.I;
                ArrayList arrayList2 = sr3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        z77 z77Var2 = (z77) arrayList.get(i);
                        if (z77Var2 == null || (F02 = z77Var2.F0()) == null || F02.id != document.id) {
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
                        z77 z77Var3 = (z77) arrayList2.get(i2);
                        if (z77Var3 != null && (F0 = z77Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, z77Var);
                                sr3Var.getMessagesStorage().a.c(new nr3(sr3Var, z77Var, (byte) 2));
                            }
                            sr3Var.getNotificationCenter().k(or7.e5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                sr3Var.getNotificationCenter().k(or7.e5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = sr3Var.I;
                ArrayList arrayList4 = sr3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((z77) arrayList4.get(i3)).F0() != null && ((z77) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, z77Var);
                                sr3Var.J.put(z77Var.e1(), z77Var);
                                p1 p1Var = sr3Var.T;
                                gl.r(p1Var);
                                gl.e3(p1Var, 60000L);
                            } else if (((z77) arrayList3.get(i4)).F0() == null || ((z77) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        sr3Var.getNotificationCenter().k(or7.e5, new Object[0]);
                        sr3Var.getMessagesStorage().a.c(new nr3(sr3Var, z77Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
