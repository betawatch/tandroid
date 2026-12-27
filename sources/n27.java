// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class n27 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ ls7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ n27(c57 c57Var, ls7 ls7Var, TLRPC.Message message) {
        this.b = c57Var;
        this.c = ls7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        ls7 ls7Var = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57Var.getNotificationCenter().k(72, message, ls7Var);
                break;
            default:
                dv6 dv6Var = c57Var.E1;
                HashMap hashMap = c57Var.D1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(ls7Var);
                hashMap.put(ls7Var, message);
                dv6 dv6Var2 = c57Var.C1;
                ArrayList arrayList = (ArrayList) dv6Var2.f(ls7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                dv6Var2.k(ls7Var.a, arrayList);
                if (hh7.w0(message) == 0) {
                    if (message2 != null) {
                        dv6Var.e(message2.id);
                    }
                    dv6Var.k(message.id, ls7Var);
                }
                c57Var.getNotificationCenter().k(72, message, ls7Var);
                break;
        }
    }

    public /* synthetic */ n27(c57 c57Var, TLRPC.Message message, ls7 ls7Var) {
        this.b = c57Var;
        this.d = message;
        this.c = ls7Var;
    }
}
