// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class fx6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ dn7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ fx6(uz6 uz6Var, dn7 dn7Var, TLRPC.Message message) {
        this.b = uz6Var;
        this.c = dn7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        dn7 dn7Var = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.getNotificationCenter().k(72, message, dn7Var);
                break;
            default:
                kp6 kp6Var = uz6Var.B1;
                HashMap hashMap = uz6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(dn7Var);
                hashMap.put(dn7Var, message);
                kp6 kp6Var2 = uz6Var.z1;
                ArrayList arrayList = (ArrayList) kp6Var2.f(dn7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                kp6Var2.k(dn7Var.a, arrayList);
                if (fc7.w0(message) == 0) {
                    if (message2 != null) {
                        kp6Var.e(message2.id);
                    }
                    kp6Var.k(message.id, dn7Var);
                }
                uz6Var.getNotificationCenter().k(72, message, dn7Var);
                break;
        }
    }

    public /* synthetic */ fx6(uz6 uz6Var, TLRPC.Message message, dn7 dn7Var) {
        this.b = uz6Var;
        this.d = message;
        this.c = dn7Var;
    }
}
