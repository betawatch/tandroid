// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ m74 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ ce7(mj7 mj7Var, m74 m74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = m74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        m74 m74Var = this.c;
        mj7 mj7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                m74Var.b(mj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new mf7(mj7Var, m74Var, b2));
                break;
            case 1:
                m74Var.b(mj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new mf7(mj7Var, m74Var, (byte) 2));
                break;
            default:
                mj7 mj7Var2 = this.b;
                am7 messagesStorage = mj7Var2.getMessagesStorage();
                m74 m74Var2 = this.c;
                ArrayList arrayList = m74Var2.a;
                ce7 ce7Var = new ce7(mj7Var2, m74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new jy6(messagesStorage, arrayList, ce7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
