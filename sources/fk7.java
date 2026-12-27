// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ hb4 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ fk7(wp7 wp7Var, hb4 hb4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = hb4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        hb4 hb4Var = this.c;
        wp7 wp7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                hb4Var.b(wp7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                an.h3(new jl7(wp7Var, hb4Var, b2));
                break;
            case 1:
                hb4Var.b(wp7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                an.h3(new jl7(wp7Var, hb4Var, (byte) 2));
                break;
            default:
                wp7 wp7Var2 = this.b;
                ms7 messagesStorage = wp7Var2.getMessagesStorage();
                hb4 hb4Var2 = this.c;
                ArrayList arrayList = hb4Var2.a;
                fk7 fk7Var = new fk7(wp7Var2, hb4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.K(new t47(messagesStorage, arrayList, fk7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
