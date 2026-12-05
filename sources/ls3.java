// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ls3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ e97 d;

    public /* synthetic */ ls3(os3 os3Var, TLRPC.Document document, e97 e97Var, byte b) {
        this.a = b;
        this.b = os3Var;
        this.c = document;
        this.d = e97Var;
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
        e97 e97Var = this.d;
        TLRPC.Document document = this.c;
        os3 os3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = os3Var.I;
                ArrayList arrayList2 = os3Var.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        e97 e97Var2 = (e97) arrayList.get(i);
                        if (e97Var2 == null || (F02 = e97Var2.F0()) == null || F02.id != document.id) {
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
                        e97 e97Var3 = (e97) arrayList2.get(i2);
                        if (e97Var3 != null && (F0 = e97Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, e97Var);
                                os3Var.getMessagesStorage().a.b(new js3(os3Var, e97Var, (byte) 2));
                            }
                            os3Var.getNotificationCenter().k(rt7.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                os3Var.getNotificationCenter().k(rt7.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = os3Var.I;
                ArrayList arrayList4 = os3Var.H;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((e97) arrayList4.get(i3)).F0() != null && ((e97) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, e97Var);
                                os3Var.J.put(e97Var.f1(), e97Var);
                                p1 p1Var = os3Var.T;
                                pl.r(p1Var);
                                pl.f3(p1Var, 60000L);
                            } else if (((e97) arrayList3.get(i4)).F0() == null || ((e97) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        os3Var.getNotificationCenter().k(rt7.g5, new Object[0]);
                        os3Var.getMessagesStorage().a.b(new js3(os3Var, e97Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
