// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class hl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ hl7(wp7 wp7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                dl7 dl7Var = wp7Var.v5;
                if (tL_webBrowserSettings != null) {
                    wp7Var.w5 = tL_webBrowserSettings;
                    wp7Var.getNotificationCenter().k(q28.a6, new Object[0]);
                }
                an.r(dl7Var);
                an.i3(dl7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    wp7Var.w5 = tL_webBrowserSettings;
                    wp7Var.getNotificationCenter().k(q28.a6, new Object[0]);
                    break;
                }
                break;
        }
    }
}
