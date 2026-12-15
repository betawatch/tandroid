// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class be7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ l74 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ be7(lj7 lj7Var, l74 l74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = l74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        l74 l74Var = this.c;
        lj7 lj7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                l74Var.b(lj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new lf7(lj7Var, l74Var, b2));
                break;
            case 1:
                l74Var.b(lj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new lf7(lj7Var, l74Var, (byte) 2));
                break;
            default:
                lj7 lj7Var2 = this.b;
                zl7 messagesStorage = lj7Var2.getMessagesStorage();
                l74 l74Var2 = this.c;
                ArrayList arrayList = l74Var2.a;
                be7 be7Var = new be7(lj7Var2, l74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new iy6(messagesStorage, arrayList, be7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
