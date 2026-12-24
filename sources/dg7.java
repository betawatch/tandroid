// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ dg7(pk7 pk7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    pk7Var.s5 = tL_webBrowserSettings;
                    pk7Var.getNotificationCenter().k(xw7.Z5, new Object[0]);
                    break;
                }
                break;
            default:
                cg7 cg7Var = pk7Var.r5;
                if (tL_webBrowserSettings != null) {
                    pk7Var.s5 = tL_webBrowserSettings;
                    pk7Var.getNotificationCenter().k(xw7.Z5, new Object[0]);
                }
                bm.r(cg7Var);
                bm.h3(cg7Var, 3600010L);
                break;
        }
    }
}
