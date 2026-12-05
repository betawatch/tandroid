// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class bg7 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;

    public /* synthetic */ bg7(kh7 kh7Var, byte b) {
        this.a = b;
        this.b = kh7Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (kh7Var.Z4 != messages_availableeffects) {
                    kh7Var.Z4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        em.g(kh7Var.currentAccount).f(kh7Var.Z4.documents);
                    }
                    kh7Var.getNotificationCenter().k(rt7.x3, new Object[0]);
                }
                kh7Var.Y4 = false;
                break;
            case 1:
                pl.e3(new fd7(kh7Var, (TLRPC.TL_help_appConfig) obj, (byte) 0));
                break;
            default:
                pl.e3(new zc7(kh7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                break;
        }
    }
}
