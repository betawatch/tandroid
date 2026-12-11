// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ev6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ rx6 b;
    public final /* synthetic */ yk7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ ev6(rx6 rx6Var, yk7 yk7Var, TLRPC.Message message) {
        this.b = rx6Var;
        this.c = yk7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        yk7 yk7Var = this.c;
        rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                rx6Var.getNotificationCenter().k(72, message, yk7Var);
                break;
            default:
                vn6 vn6Var = rx6Var.B1;
                HashMap hashMap = rx6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(yk7Var);
                hashMap.put(yk7Var, message);
                vn6 vn6Var2 = rx6Var.z1;
                ArrayList arrayList = (ArrayList) vn6Var2.f(yk7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                vn6Var2.k(yk7Var.a, arrayList);
                if (ca7.v0(message) == 0) {
                    if (message2 != null) {
                        vn6Var.e(message2.id);
                    }
                    vn6Var.k(message.id, yk7Var);
                }
                rx6Var.getNotificationCenter().k(72, message, yk7Var);
                break;
        }
    }

    public /* synthetic */ ev6(rx6 rx6Var, TLRPC.Message message, yk7 yk7Var) {
        this.b = rx6Var;
        this.d = message;
        this.c = yk7Var;
    }
}
