// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ks3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ u87 d;

    public /* synthetic */ ks3(ns3 ns3Var, TLRPC.Document document, u87 u87Var, byte b) {
        this.a = b;
        this.b = ns3Var;
        this.c = document;
        this.d = u87Var;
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
        u87 u87Var = this.d;
        TLRPC.Document document = this.c;
        ns3 ns3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = ns3Var.I;
                ArrayList arrayList2 = ns3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        u87 u87Var2 = (u87) arrayList.get(i);
                        if (u87Var2 == null || (F02 = u87Var2.F0()) == null || F02.id != document.id) {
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
                        u87 u87Var3 = (u87) arrayList2.get(i2);
                        if (u87Var3 != null && (F0 = u87Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, u87Var);
                                ns3Var.getMessagesStorage().a.b(new is3(ns3Var, u87Var, (byte) 2));
                            }
                            ns3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ns3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ns3Var.I;
                ArrayList arrayList4 = ns3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((u87) arrayList4.get(i3)).F0() != null && ((u87) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, u87Var);
                                ns3Var.J.put(u87Var.f1(), u87Var);
                                p1 p1Var = ns3Var.T;
                                pl.r(p1Var);
                                pl.f3(p1Var, 60000L);
                            } else if (((u87) arrayList3.get(i4)).F0() == null || ((u87) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        ns3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                        ns3Var.getMessagesStorage().a.b(new is3(ns3Var, u87Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
