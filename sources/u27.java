// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class u27 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ i57 b;
    public final /* synthetic */ ps7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ u27(i57 i57Var, ps7 ps7Var, TLRPC.Message message) {
        this.b = i57Var;
        this.c = ps7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        ps7 ps7Var = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57Var.getNotificationCenter().k(72, message, ps7Var);
                break;
            default:
                jv6 jv6Var = i57Var.E1;
                HashMap hashMap = i57Var.D1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(ps7Var);
                hashMap.put(ps7Var, message);
                jv6 jv6Var2 = i57Var.C1;
                ArrayList arrayList = (ArrayList) jv6Var2.f(ps7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                jv6Var2.k(ps7Var.a, arrayList);
                if (qh7.w0(message) == 0) {
                    if (message2 != null) {
                        jv6Var.e(message2.id);
                    }
                    jv6Var.k(message.id, ps7Var);
                }
                i57Var.getNotificationCenter().k(72, message, ps7Var);
                break;
        }
    }

    public /* synthetic */ u27(i57 i57Var, TLRPC.Message message, ps7 ps7Var) {
        this.b = i57Var;
        this.d = message;
        this.c = ps7Var;
    }
}
