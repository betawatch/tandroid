// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class oh7 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;

    public /* synthetic */ oh7(xi7 xi7Var, byte b) {
        this.a = b;
        this.b = xi7Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (xi7Var.b5 != messages_availableeffects) {
                    xi7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(xi7Var.currentAccount).f(xi7Var.b5.documents);
                    }
                    xi7Var.getNotificationCenter().k(dv7.x3, new Object[0]);
                }
                xi7Var.a5 = false;
                break;
            case 1:
                bm.f3(new le7(xi7Var, (TLRPC.TL_help_appConfig) obj, (byte) 5));
                break;
            default:
                bm.f3(new oe7(xi7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
