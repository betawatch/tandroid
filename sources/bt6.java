// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bt6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ov6 b;
    public final /* synthetic */ ui7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ bt6(ov6 ov6Var, ui7 ui7Var, TLRPC.Message message) {
        this.b = ov6Var;
        this.c = ui7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        ui7 ui7Var = this.c;
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                ov6Var.getNotificationCenter().k(70, message, ui7Var);
                break;
            default:
                gl6 gl6Var = ov6Var.B1;
                HashMap hashMap = ov6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(ui7Var);
                hashMap.put(ui7Var, message);
                gl6 gl6Var2 = ov6Var.z1;
                ArrayList arrayList = (ArrayList) gl6Var2.f(ui7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                gl6Var2.k(ui7Var.a, arrayList);
                if (a87.v0(message) == 0) {
                    if (message2 != null) {
                        gl6Var.e(message2.id);
                    }
                    gl6Var.k(message.id, ui7Var);
                }
                ov6Var.getNotificationCenter().k(70, message, ui7Var);
                break;
        }
    }

    public /* synthetic */ bt6(ov6 ov6Var, TLRPC.Message message, ui7 ui7Var) {
        this.b = ov6Var;
        this.d = message;
        this.c = ui7Var;
    }
}
