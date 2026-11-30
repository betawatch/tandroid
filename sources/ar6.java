// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ar6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ot6 b;
    public final /* synthetic */ qg7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ ar6(ot6 ot6Var, qg7 qg7Var, TLRPC.Message message) {
        this.b = ot6Var;
        this.c = qg7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        qg7 qg7Var = this.c;
        ot6 ot6Var = this.b;
        switch (b) {
            case 0:
                ot6Var.getNotificationCenter().k(70, message, qg7Var);
                break;
            default:
                ej6 ej6Var = ot6Var.B1;
                HashMap hashMap = ot6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(qg7Var);
                hashMap.put(qg7Var, message);
                ej6 ej6Var2 = ot6Var.z1;
                ArrayList arrayList = (ArrayList) ej6Var2.f(qg7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                ej6Var2.k(qg7Var.a, arrayList);
                if (y57.v0(message) == 0) {
                    if (message2 != null) {
                        ej6Var.e(message2.id);
                    }
                    ej6Var.k(message.id, qg7Var);
                }
                ot6Var.getNotificationCenter().k(70, message, qg7Var);
                break;
        }
    }

    public /* synthetic */ ar6(ot6 ot6Var, TLRPC.Message message, qg7 qg7Var) {
        this.b = ot6Var;
        this.d = message;
        this.c = qg7Var;
    }
}
