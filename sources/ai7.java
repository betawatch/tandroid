// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ai7 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;

    public /* synthetic */ ai7(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (lj7Var.b5 != messages_availableeffects) {
                    lj7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(lj7Var.currentAccount).f(lj7Var.b5.documents);
                    }
                    lj7Var.getNotificationCenter().k(rv7.x3, new Object[0]);
                }
                lj7Var.a5 = false;
                break;
            case 1:
                bm.f3(new af7(lj7Var, (TLRPC.TL_help_appConfig) obj, (byte) 4));
                break;
            default:
                bm.f3(new cf7(lj7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
