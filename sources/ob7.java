// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ob7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ o64 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ ob7(yg7 yg7Var, o64 o64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = o64Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        o64 o64Var = this.c;
        yg7 yg7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                o64Var.b(yg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ol.d3(new pc7(yg7Var, o64Var, b2));
                break;
            case 1:
                o64Var.b(yg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ol.d3(new pc7(yg7Var, o64Var, (byte) 2));
                break;
            default:
                yg7 yg7Var2 = this.b;
                oj7 messagesStorage = yg7Var2.getMessagesStorage();
                o64 o64Var2 = this.c;
                ArrayList arrayList = o64Var2.a;
                ob7 ob7Var = new ob7(yg7Var2, o64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new zv6(messagesStorage, arrayList, ob7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
