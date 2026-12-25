// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class dx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ qh7 d;

    public /* synthetic */ dx3(gx3 gx3Var, TLRPC.Document document, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = gx3Var;
        this.c = document;
        this.d = qh7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        TLRPC.Document I0;
        TLRPC.Document I02;
        byte b2 = this.a;
        qh7 qh7Var = this.d;
        TLRPC.Document document = this.c;
        gx3 gx3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = gx3Var.L;
                ArrayList arrayList2 = gx3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        qh7 qh7Var2 = (qh7) arrayList.get(i);
                        if (qh7Var2 == null || (I02 = qh7Var2.I0()) == null || I02.id != document.id) {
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
                        qh7 qh7Var3 = (qh7) arrayList2.get(i2);
                        if (qh7Var3 != null && (I0 = qh7Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, qh7Var);
                                gx3Var.getMessagesStorage().a.b(new bx3(gx3Var, qh7Var, (byte) 2));
                            }
                            gx3Var.getNotificationCenter().k(v28.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                gx3Var.getNotificationCenter().k(v28.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = gx3Var.L;
                ArrayList arrayList4 = gx3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((qh7) arrayList4.get(i3)).I0() != null && ((qh7) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, qh7Var);
                                gx3Var.M.put(qh7Var.i1(), qh7Var);
                                o1 o1Var = gx3Var.W;
                                cn.r(o1Var);
                                cn.h3(o1Var, 60000L);
                            } else if (((qh7) arrayList3.get(i4)).I0() == null || ((qh7) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        gx3Var.getNotificationCenter().k(v28.k5, new Object[0]);
                        gx3Var.getMessagesStorage().a.b(new bx3(gx3Var, qh7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
