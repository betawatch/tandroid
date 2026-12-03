// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class tt6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gw6 b;
    public final /* synthetic */ nj7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ tt6(gw6 gw6Var, nj7 nj7Var, TLRPC.Message message) {
        this.b = gw6Var;
        this.c = nj7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        nj7 nj7Var = this.c;
        gw6 gw6Var = this.b;
        switch (b) {
            case 0:
                gw6Var.getNotificationCenter().k(70, message, nj7Var);
                break;
            default:
                zl6 zl6Var = gw6Var.B1;
                HashMap hashMap = gw6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(nj7Var);
                hashMap.put(nj7Var, message);
                zl6 zl6Var2 = gw6Var.z1;
                ArrayList arrayList = (ArrayList) zl6Var2.f(nj7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                zl6Var2.k(nj7Var.a, arrayList);
                if (s87.v0(message) == 0) {
                    if (message2 != null) {
                        zl6Var.e(message2.id);
                    }
                    zl6Var.k(message.id, nj7Var);
                }
                gw6Var.getNotificationCenter().k(70, message, nj7Var);
                break;
        }
    }

    public /* synthetic */ tt6(gw6 gw6Var, TLRPC.Message message, nj7 nj7Var) {
        this.b = gw6Var;
        this.d = message;
        this.c = nj7Var;
    }
}
