// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class pb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ o64 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ pb7(zg7 zg7Var, o64 o64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = zg7Var;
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
        zg7 zg7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                o64Var.b(zg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ol.d3(new qc7(zg7Var, o64Var, b2));
                break;
            case 1:
                o64Var.b(zg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ol.d3(new qc7(zg7Var, o64Var, (byte) 2));
                break;
            default:
                zg7 zg7Var2 = this.b;
                pj7 messagesStorage = zg7Var2.getMessagesStorage();
                o64 o64Var2 = this.c;
                ArrayList arrayList = o64Var2.a;
                pb7 pb7Var = new pb7(zg7Var2, o64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new aw6(messagesStorage, arrayList, pb7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
