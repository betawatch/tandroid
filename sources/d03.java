// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class d03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ d03(j03 j03Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = j03Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                j03 j03Var = this.b;
                Utilities.e.b(new d03(j03Var, this.c, this.d, (byte) 1));
                if (!j03Var.e) {
                    j03Var.e = true;
                    et7 messagesStorage = j03Var.getMessagesStorage();
                    messagesStorage.a.b(new fs7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                j03 j03Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                j03Var2.o0 = hashMap;
                j03Var2.p0 = hashMap2;
                break;
        }
    }
}
