// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class t87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ v44 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ t87(ce7 ce7Var, v44 v44Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = v44Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        v44 v44Var = this.c;
        ce7 ce7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                v44Var.b(ce7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new u97(ce7Var, v44Var, b2));
                break;
            case 1:
                v44Var.b(ce7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new u97(ce7Var, v44Var, (byte) 2));
                break;
            default:
                ce7 ce7Var2 = this.b;
                rg7 messagesStorage = ce7Var2.getMessagesStorage();
                v44 v44Var2 = this.c;
                ArrayList arrayList = v44Var2.a;
                t87 t87Var = new t87(ce7Var2, v44Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new ht6(messagesStorage, arrayList, t87Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
