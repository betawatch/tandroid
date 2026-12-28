// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ bx2(hx2 hx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = hx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hx2 hx2Var = this.b;
                Utilities.e.b(new bx2(hx2Var, this.c, this.d, (byte) 1));
                if (!hx2Var.e) {
                    hx2Var.e = true;
                    xl7 messagesStorage = hx2Var.getMessagesStorage();
                    messagesStorage.a.b(new tk7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                hx2 hx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                hx2Var2.o0 = hashMap;
                hx2Var2.p0 = hashMap2;
                break;
        }
    }
}
