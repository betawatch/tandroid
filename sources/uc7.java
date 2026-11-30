// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class uc7 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;

    public /* synthetic */ uc7(ce7 ce7Var, byte b) {
        this.a = b;
        this.b = ce7Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ce7Var.X4 != messages_availableeffects) {
                    ce7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        vl.g(ce7Var.currentAccount).f(ce7Var.X4.documents);
                    }
                    ce7Var.getNotificationCenter().k(ep7.w3, new Object[0]);
                }
                ce7Var.W4 = false;
                break;
            case 1:
                gl.d3(new ro6(ce7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                break;
            default:
                gl.d3(new v97(ce7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
