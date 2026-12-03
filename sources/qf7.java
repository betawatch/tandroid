// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf7 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;

    public /* synthetic */ qf7(yg7 yg7Var, byte b) {
        this.a = b;
        this.b = yg7Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (yg7Var.X4 != messages_availableeffects) {
                    yg7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        dm.g(yg7Var.currentAccount).f(yg7Var.X4.documents);
                    }
                    yg7Var.getNotificationCenter().k(ds7.v3, new Object[0]);
                }
                yg7Var.W4 = false;
                break;
            case 1:
                ol.d3(new lr6(yg7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                break;
            default:
                ol.d3(new qc7(yg7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
