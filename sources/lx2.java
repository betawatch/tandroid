// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ lx2(sx2 sx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = sx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sx2 sx2Var = this.b;
                Utilities.e.b(new lx2(sx2Var, this.c, this.d, (byte) 1));
                if (!sx2Var.e) {
                    sx2Var.e = true;
                    ml7 messagesStorage = sx2Var.getMessagesStorage();
                    messagesStorage.a.b(new lk7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                sx2 sx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                sx2Var2.l0 = hashMap;
                sx2Var2.m0 = hashMap2;
                break;
        }
    }
}
