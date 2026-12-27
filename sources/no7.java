// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class no7 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;

    public /* synthetic */ no7(wp7 wp7Var, byte b) {
        this.a = b;
        this.b = wp7Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (wp7Var.f5 != messages_availableeffects) {
                    wp7Var.f5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        pn.g(wp7Var.currentAccount).f(wp7Var.f5.documents);
                    }
                    wp7Var.getNotificationCenter().k(q28.A3, new Object[0]);
                }
                wp7Var.e5 = false;
                break;
            case 1:
                an.h3(new md7(wp7Var, (TLRPC.TL_help_appConfig) obj, (byte) 15));
                break;
            default:
                an.h3(new hl7(wp7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
