// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class is3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ z77 d;

    public /* synthetic */ is3(ls3 ls3Var, TLRPC.Document document, z77 z77Var, byte b) {
        this.a = b;
        this.b = ls3Var;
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
        TLRPC.Document I0;
        TLRPC.Document I02;
        byte b2 = this.a;
        z77 z77Var = this.d;
        TLRPC.Document document = this.c;
        ls3 ls3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = ls3Var.L;
                ArrayList arrayList2 = ls3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        z77 z77Var2 = (z77) arrayList.get(i);
                        if (z77Var2 == null || (I02 = z77Var2.I0()) == null || I02.id != document.id) {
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
                        if (z77Var3 != null && (I0 = z77Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, z77Var);
                                ls3Var.getMessagesStorage().a.b(new gs3(ls3Var, z77Var, (byte) 2));
                            }
                            ls3Var.getNotificationCenter().k(ws7.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                ls3Var.getNotificationCenter().k(ws7.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ls3Var.L;
                ArrayList arrayList4 = ls3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((z77) arrayList4.get(i3)).I0() != null && ((z77) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, z77Var);
                                ls3Var.M.put(z77Var.j1(), z77Var);
                                o1 o1Var = ls3Var.W;
                                pm.r(o1Var);
                                pm.i3(o1Var, 60000L);
                            } else if (((z77) arrayList3.get(i4)).I0() == null || ((z77) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        ls3Var.getNotificationCenter().k(ws7.k5, new Object[0]);
                        ls3Var.getMessagesStorage().a.b(new gs3(ls3Var, z77Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
