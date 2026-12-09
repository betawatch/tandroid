// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class nd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ w64 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ nd7(xi7 xi7Var, w64 w64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = w64Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        w64 w64Var = this.c;
        xi7 xi7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                w64Var.b(xi7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new xe7(xi7Var, w64Var, b2));
                break;
            case 1:
                w64Var.b(xi7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new xe7(xi7Var, w64Var, (byte) 2));
                break;
            default:
                xi7 xi7Var2 = this.b;
                ml7 messagesStorage = xi7Var2.getMessagesStorage();
                w64 w64Var2 = this.c;
                ArrayList arrayList = w64Var2.a;
                nd7 nd7Var = new nd7(xi7Var2, w64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new wx6(messagesStorage, arrayList, nd7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
