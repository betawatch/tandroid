// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class uk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ ib4 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ uk7(kq7 kq7Var, ib4 ib4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = ib4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        ib4 ib4Var = this.c;
        kq7 kq7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                ib4Var.b(kq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                an.h3(new yl7(kq7Var, ib4Var, b2));
                break;
            case 1:
                ib4Var.b(kq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                an.h3(new yl7(kq7Var, ib4Var, (byte) 2));
                break;
            default:
                kq7 kq7Var2 = this.b;
                at7 messagesStorage = kq7Var2.getMessagesStorage();
                ib4 ib4Var2 = this.c;
                ArrayList arrayList = ib4Var2.a;
                uk7 uk7Var = new uk7(kq7Var2, ib4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.K(new h57(messagesStorage, arrayList, uk7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
