// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ic7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ s64 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ ic7(qh7 qh7Var, s64 s64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = s64Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        s64 s64Var = this.c;
        qh7 qh7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                s64Var.b(qh7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ul.e3(new sd7(qh7Var, s64Var, b2));
                break;
            case 1:
                s64Var.b(qh7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ul.e3(new sd7(qh7Var, s64Var, (byte) 2));
                break;
            default:
                qh7 qh7Var2 = this.b;
                gk7 messagesStorage = qh7Var2.getMessagesStorage();
                s64 s64Var2 = this.c;
                ArrayList arrayList = s64Var2.a;
                ic7 ic7Var = new ic7(qh7Var2, s64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new rw6(messagesStorage, arrayList, ic7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
