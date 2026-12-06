// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ gx2(nx2 nx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = nx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nx2 nx2Var = this.b;
                Utilities.e.b(new gx2(nx2Var, this.c, this.d, (byte) 1));
                if (!nx2Var.e) {
                    nx2Var.e = true;
                    gk7 messagesStorage = nx2Var.getMessagesStorage();
                    messagesStorage.a.b(new fj7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                nx2 nx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                nx2Var2.l0 = hashMap;
                nx2Var2.m0 = hashMap2;
                break;
        }
    }
}
