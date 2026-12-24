// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class sx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ sx2(yx2 yx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = yx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yx2 yx2Var = this.b;
                Utilities.e.b(new sx2(yx2Var, this.c, this.d, (byte) 1));
                if (!yx2Var.e) {
                    yx2Var.e = true;
                    en7 messagesStorage = yx2Var.getMessagesStorage();
                    messagesStorage.a.b(new em7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                yx2 yx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                yx2Var2.l0 = hashMap;
                yx2Var2.m0 = hashMap2;
                break;
        }
    }
}
