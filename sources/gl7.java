// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class gl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ ob4 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ gl7(pq7 pq7Var, ob4 ob4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = ob4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        ob4 ob4Var = this.c;
        pq7 pq7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                ob4Var.b(pq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new hm7(pq7Var, ob4Var, b2));
                break;
            case 1:
                ob4Var.b(pq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new hm7(pq7Var, ob4Var, (byte) 2));
                break;
            default:
                pq7 pq7Var2 = this.b;
                et7 messagesStorage = pq7Var2.getMessagesStorage();
                ob4 ob4Var2 = this.c;
                ArrayList arrayList = ob4Var2.a;
                gl7 gl7Var = new gl7(pq7Var2, ob4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new o57(messagesStorage, arrayList, gl7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
