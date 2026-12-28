// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ s74 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ rd7(gj7 gj7Var, s74 s74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = s74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        s74 s74Var = this.c;
        gj7 gj7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                s74Var.b(gj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                nm.h3(new ue7(gj7Var, s74Var, b2));
                break;
            case 1:
                s74Var.b(gj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                nm.h3(new ue7(gj7Var, s74Var, (byte) 2));
                break;
            default:
                gj7 gj7Var2 = this.b;
                xl7 messagesStorage = gj7Var2.getMessagesStorage();
                s74 s74Var2 = this.c;
                ArrayList arrayList = s74Var2.a;
                rd7 rd7Var = new rd7(gj7Var2, s74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.K(new jy6(messagesStorage, arrayList, rd7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
