// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ut6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ hw6 b;
    public final /* synthetic */ oj7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ ut6(hw6 hw6Var, oj7 oj7Var, TLRPC.Message message) {
        this.b = hw6Var;
        this.c = oj7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        oj7 oj7Var = this.c;
        hw6 hw6Var = this.b;
        switch (b) {
            case 0:
                hw6Var.getNotificationCenter().k(70, message, oj7Var);
                break;
            default:
                am6 am6Var = hw6Var.B1;
                HashMap hashMap = hw6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(oj7Var);
                hashMap.put(oj7Var, message);
                am6 am6Var2 = hw6Var.z1;
                ArrayList arrayList = (ArrayList) am6Var2.f(oj7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                am6Var2.k(oj7Var.a, arrayList);
                if (t87.v0(message) == 0) {
                    if (message2 != null) {
                        am6Var.e(message2.id);
                    }
                    am6Var.k(message.id, oj7Var);
                }
                hw6Var.getNotificationCenter().k(70, message, oj7Var);
                break;
        }
    }

    public /* synthetic */ ut6(hw6 hw6Var, TLRPC.Message message, oj7 oj7Var) {
        this.b = hw6Var;
        this.d = message;
        this.c = oj7Var;
    }
}
