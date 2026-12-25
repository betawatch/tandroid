// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class b03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ b03(h03 h03Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = h03Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h03 h03Var = this.b;
                Utilities.e.b(new b03(h03Var, this.c, this.d, (byte) 1));
                if (!h03Var.e) {
                    h03Var.e = true;
                    qs7 messagesStorage = h03Var.getMessagesStorage();
                    messagesStorage.a.b(new rr7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                h03 h03Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                h03Var2.o0 = hashMap;
                h03Var2.p0 = hashMap2;
                break;
        }
    }
}
