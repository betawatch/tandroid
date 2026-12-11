// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class jx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ jx2(px2 px2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = px2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                px2 px2Var = this.b;
                Utilities.e.b(new jx2(px2Var, this.c, this.d, (byte) 1));
                if (!px2Var.e) {
                    px2Var.e = true;
                    zk7 messagesStorage = px2Var.getMessagesStorage();
                    messagesStorage.a.b(new yj7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                px2 px2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                px2Var2.l0 = hashMap;
                px2Var2.m0 = hashMap2;
                break;
        }
    }
}
