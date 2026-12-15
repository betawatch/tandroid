// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ff7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ ff7(oj7 oj7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                af7 af7Var = oj7Var.r5;
                if (tL_webBrowserSettings != null) {
                    oj7Var.s5 = tL_webBrowserSettings;
                    oj7Var.getNotificationCenter().k(uv7.W5, new Object[0]);
                }
                bm.r(af7Var);
                bm.g3(af7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    oj7Var.s5 = tL_webBrowserSettings;
                    oj7Var.getNotificationCenter().k(uv7.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
