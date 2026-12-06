// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ps3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ k97 d;

    public /* synthetic */ ps3(ss3 ss3Var, TLRPC.Document document, k97 k97Var, byte b) {
        this.a = b;
        this.b = ss3Var;
        this.c = document;
        this.d = k97Var;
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
        k97 k97Var = this.d;
        TLRPC.Document document = this.c;
        ss3 ss3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = ss3Var.I;
                ArrayList arrayList2 = ss3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        k97 k97Var2 = (k97) arrayList.get(i);
                        if (k97Var2 == null || (F02 = k97Var2.F0()) == null || F02.id != document.id) {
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
                        k97 k97Var3 = (k97) arrayList2.get(i2);
                        if (k97Var3 != null && (F0 = k97Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, k97Var);
                                ss3Var.getMessagesStorage().a.b(new ns3(ss3Var, k97Var, (byte) 2));
                            }
                            ss3Var.getNotificationCenter().k(yt7.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ss3Var.getNotificationCenter().k(yt7.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ss3Var.I;
                ArrayList arrayList4 = ss3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((k97) arrayList4.get(i3)).F0() != null && ((k97) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, k97Var);
                                ss3Var.J.put(k97Var.f1(), k97Var);
                                p1 p1Var = ss3Var.T;
                                ul.r(p1Var);
                                ul.f3(p1Var, 60000L);
                            } else if (((k97) arrayList3.get(i4)).F0() == null || ((k97) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        ss3Var.getNotificationCenter().k(yt7.g5, new Object[0]);
                        ss3Var.getMessagesStorage().a.b(new ns3(ss3Var, k97Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
