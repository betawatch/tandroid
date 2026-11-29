// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd7 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;

    public /* synthetic */ qd7(ye7 ye7Var, byte b) {
        this.a = b;
        this.b = ye7Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ye7Var.Y4 != messages_availableeffects) {
                    ye7Var.Y4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        wm.g(ye7Var.currentAccount).f(ye7Var.Y4.documents);
                    }
                    ye7Var.getNotificationCenter().k(op7.v3, new Object[0]);
                }
                ye7Var.X4 = false;
                break;
            case 1:
                hm.c3(new sa7(ye7Var, (TLRPC.TL_help_appConfig) obj, (byte) 0));
                break;
            default:
                hm.c3(new ra7(ye7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
