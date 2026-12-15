// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ cf7(lj7 lj7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                xe7 xe7Var = lj7Var.r5;
                if (tL_webBrowserSettings != null) {
                    lj7Var.s5 = tL_webBrowserSettings;
                    lj7Var.getNotificationCenter().k(rv7.W5, new Object[0]);
                }
                bm.r(xe7Var);
                bm.g3(xe7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    lj7Var.s5 = tL_webBrowserSettings;
                    lj7Var.getNotificationCenter().k(rv7.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
