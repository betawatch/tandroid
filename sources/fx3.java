// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class fx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ fi7 d;

    public /* synthetic */ fx3(ix3 ix3Var, TLRPC.Document document, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = ix3Var;
        this.c = document;
        this.d = fi7Var;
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
        fi7 fi7Var = this.d;
        TLRPC.Document document = this.c;
        ix3 ix3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = ix3Var.L;
                ArrayList arrayList2 = ix3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        fi7 fi7Var2 = (fi7) arrayList.get(i);
                        if (fi7Var2 == null || (I02 = fi7Var2.I0()) == null || I02.id != document.id) {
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
                        fi7 fi7Var3 = (fi7) arrayList2.get(i2);
                        if (fi7Var3 != null && (I0 = fi7Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, fi7Var);
                                ix3Var.getMessagesStorage().a.b(new dx3(ix3Var, fi7Var, (byte) 2));
                            }
                            ix3Var.getNotificationCenter().k(j38.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ix3Var.getNotificationCenter().k(j38.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ix3Var.L;
                ArrayList arrayList4 = ix3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((fi7) arrayList4.get(i3)).I0() != null && ((fi7) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, fi7Var);
                                ix3Var.M.put(fi7Var.i1(), fi7Var);
                                o1 o1Var = ix3Var.W;
                                cn.r(o1Var);
                                cn.h3(o1Var, 60000L);
                            } else if (((fi7) arrayList3.get(i4)).I0() == null || ((fi7) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        ix3Var.getNotificationCenter().k(j38.k5, new Object[0]);
                        ix3Var.getMessagesStorage().a.b(new dx3(ix3Var, fi7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
