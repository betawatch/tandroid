// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ bx2(ix2 ix2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = ix2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ix2 ix2Var = this.b;
                Utilities.e.c(new bx2(ix2Var, this.c, this.d, (byte) 1));
                if (!ix2Var.e) {
                    ix2Var.e = true;
                    oj7 messagesStorage = ix2Var.getMessagesStorage();
                    messagesStorage.a.c(new oi7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                ix2 ix2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                ix2Var2.l0 = hashMap;
                ix2Var2.m0 = hashMap2;
                break;
        }
    }
}
