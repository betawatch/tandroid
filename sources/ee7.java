// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ee7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ m74 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ ee7(oj7 oj7Var, m74 m74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = m74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        m74 m74Var = this.c;
        oj7 oj7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                m74Var.b(oj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new of7(oj7Var, m74Var, b2));
                break;
            case 1:
                m74Var.b(oj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new of7(oj7Var, m74Var, (byte) 2));
                break;
            default:
                oj7 oj7Var2 = this.b;
                cm7 messagesStorage = oj7Var2.getMessagesStorage();
                m74 m74Var2 = this.c;
                ArrayList arrayList = m74Var2.a;
                ee7 ee7Var = new ee7(oj7Var2, m74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new ly6(messagesStorage, arrayList, ee7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
