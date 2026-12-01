// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class iw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ iw2(pw2 pw2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = pw2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pw2 pw2Var = this.b;
                Utilities.e.c(new iw2(pw2Var, this.c, this.d, (byte) 1));
                if (!pw2Var.e) {
                    pw2Var.e = true;
                    vi7 messagesStorage = pw2Var.getMessagesStorage();
                    messagesStorage.a.c(new vh7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                pw2 pw2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                pw2Var2.l0 = hashMap;
                pw2Var2.m0 = hashMap2;
                break;
        }
    }
}
