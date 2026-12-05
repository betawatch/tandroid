// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ac7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ o64 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ ac7(kh7 kh7Var, o64 o64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = kh7Var;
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
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                o64Var.b(kh7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pl.e3(new pd7(kh7Var, o64Var, (byte) 1));
                break;
            case 1:
                o64Var.b(kh7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pl.e3(new pd7(kh7Var, o64Var, (byte) 2));
                break;
            default:
                kh7 kh7Var2 = this.b;
                ak7 messagesStorage = kh7Var2.getMessagesStorage();
                o64 o64Var2 = this.c;
                ArrayList arrayList = o64Var2.a;
                ac7 ac7Var = new ac7(kh7Var2, o64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new lw6(messagesStorage, arrayList, ac7Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
