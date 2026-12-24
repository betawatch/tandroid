// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class fj7 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;

    public /* synthetic */ fj7(pk7 pk7Var, byte b) {
        this.a = b;
        this.b = pk7Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (pk7Var.b5 != messages_availableeffects) {
                    pk7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(pk7Var.currentAccount).f(pk7Var.b5.documents);
                    }
                    pk7Var.getNotificationCenter().k(xw7.A3, new Object[0]);
                }
                pk7Var.a5 = false;
                break;
            case 1:
                bm.g3(new uf7(pk7Var, (TLRPC.TL_help_appConfig) obj, (byte) 7));
                break;
            default:
                bm.g3(new dg7(pk7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                break;
        }
    }
}
