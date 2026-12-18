// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class un7 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;

    public /* synthetic */ un7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ep7Var.e5 != messages_availableeffects) {
                    ep7Var.e5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        rm.g(ep7Var.currentAccount).f(ep7Var.e5.documents);
                    }
                    ep7Var.getNotificationCenter().k(v18.x3, new Object[0]);
                }
                ep7Var.d5 = false;
                break;
            case 1:
                cm.f3(new kg7(ep7Var, (TLRPC.TL_help_appConfig) obj, (byte) 13));
                break;
            default:
                cm.f3(new uk7(ep7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
