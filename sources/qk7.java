// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ mb4 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ qk7(cq7 cq7Var, mb4 mb4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = mb4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        mb4 mb4Var = this.c;
        cq7 cq7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                mb4Var.b(cq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new ql7(cq7Var, mb4Var, b2));
                break;
            case 1:
                mb4Var.b(cq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new ql7(cq7Var, mb4Var, (byte) 2));
                break;
            default:
                cq7 cq7Var2 = this.b;
                qs7 messagesStorage = cq7Var2.getMessagesStorage();
                mb4 mb4Var2 = this.c;
                ArrayList arrayList = mb4Var2.a;
                qk7 qk7Var = new qk7(cq7Var2, mb4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new z47(messagesStorage, arrayList, qk7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
