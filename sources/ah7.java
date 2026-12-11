// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ah7 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;

    public /* synthetic */ ah7(li7 li7Var, byte b) {
        this.a = b;
        this.b = li7Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (li7Var.b5 != messages_availableeffects) {
                    li7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        pm.g(li7Var.currentAccount).f(li7Var.b5.documents);
                    }
                    li7Var.getNotificationCenter().k(ru7.x3, new Object[0]);
                }
                li7Var.a5 = false;
                break;
            case 1:
                am.f3(new zd7(li7Var, (TLRPC.TL_help_appConfig) obj, (byte) 5));
                break;
            default:
                am.f3(new ce7(li7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
