// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class az2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ az2(gz2 gz2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = gz2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gz2 gz2Var = this.b;
                Utilities.e.b(new az2(gz2Var, this.c, this.d, (byte) 1));
                if (!gz2Var.e) {
                    gz2Var.e = true;
                    sr7 messagesStorage = gz2Var.getMessagesStorage();
                    messagesStorage.a.b(new tq7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                gz2 gz2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                gz2Var2.o0 = hashMap;
                gz2Var2.p0 = hashMap2;
                break;
        }
    }
}
