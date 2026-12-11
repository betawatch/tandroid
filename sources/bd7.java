// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class bd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ u64 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ bd7(li7 li7Var, u64 u64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = u64Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        u64 u64Var = this.c;
        li7 li7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                u64Var.b(li7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                am.f3(new le7(li7Var, u64Var, b2));
                break;
            case 1:
                u64Var.b(li7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                am.f3(new le7(li7Var, u64Var, (byte) 2));
                break;
            default:
                li7 li7Var2 = this.b;
                zk7 messagesStorage = li7Var2.getMessagesStorage();
                u64 u64Var2 = this.c;
                ArrayList arrayList = u64Var2.a;
                bd7 bd7Var = new bd7(li7Var2, u64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new kx6(messagesStorage, arrayList, bd7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
