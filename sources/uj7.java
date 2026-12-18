// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class uj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ ha4 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ uj7(ep7 ep7Var, ha4 ha4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = ha4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        ha4 ha4Var = this.c;
        ep7 ep7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                ha4Var.b(ep7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cm.f3(new dl7(ep7Var, ha4Var, b2));
                break;
            case 1:
                ha4Var.b(ep7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cm.f3(new dl7(ep7Var, ha4Var, (byte) 2));
                break;
            default:
                ep7 ep7Var2 = this.b;
                sr7 messagesStorage = ep7Var2.getMessagesStorage();
                ha4 ha4Var2 = this.c;
                ArrayList arrayList = ha4Var2.a;
                uj7 uj7Var = new uj7(ep7Var2, ha4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new e47(messagesStorage, arrayList, uj7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
