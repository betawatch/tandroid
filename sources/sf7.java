// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class sf7 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;

    public /* synthetic */ sf7(ah7 ah7Var, byte b) {
        this.a = b;
        this.b = ah7Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ah7Var.Z4 != messages_availableeffects) {
                    ah7Var.Z4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        em.g(ah7Var.currentAccount).f(ah7Var.Z4.documents);
                    }
                    ah7Var.getNotificationCenter().k(es7.v3, new Object[0]);
                }
                ah7Var.Y4 = false;
                break;
            case 1:
                pl.e3(new nr6(ah7Var, (TLRPC.TL_help_appConfig) obj, (byte) 27));
                break;
            default:
                pl.e3(new rc7(ah7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                break;
        }
    }
}
