// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class di7 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;

    public /* synthetic */ di7(oj7 oj7Var, byte b) {
        this.a = b;
        this.b = oj7Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (oj7Var.b5 != messages_availableeffects) {
                    oj7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(oj7Var.currentAccount).f(oj7Var.b5.documents);
                    }
                    oj7Var.getNotificationCenter().k(uv7.x3, new Object[0]);
                }
                oj7Var.a5 = false;
                break;
            case 1:
                bm.f3(new df7(oj7Var, (TLRPC.TL_help_appConfig) obj, (byte) 4));
                break;
            default:
                bm.f3(new ff7(oj7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
