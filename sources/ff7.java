// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ff7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ j74 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ ff7(pk7 pk7Var, j74 j74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = j74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        j74 j74Var = this.c;
        pk7 pk7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                j74Var.b(pk7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.g3(new hg7(pk7Var, j74Var, b2));
                break;
            case 1:
                j74Var.b(pk7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.g3(new hg7(pk7Var, j74Var, (byte) 2));
                break;
            default:
                pk7 pk7Var2 = this.b;
                en7 messagesStorage = pk7Var2.getMessagesStorage();
                j74 j74Var2 = this.c;
                ArrayList arrayList = j74Var2.a;
                ff7 ff7Var = new ff7(pk7Var2, j74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new lz6(messagesStorage, arrayList, ff7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
