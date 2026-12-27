// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class uz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ uz2(a03 a03Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = a03Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a03 a03Var = this.b;
                Utilities.e.b(new uz2(a03Var, this.c, this.d, (byte) 1));
                if (!a03Var.e) {
                    a03Var.e = true;
                    ms7 messagesStorage = a03Var.getMessagesStorage();
                    messagesStorage.a.b(new lr7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                a03 a03Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                a03Var2.o0 = hashMap;
                a03Var2.p0 = hashMap2;
                break;
        }
    }
}
