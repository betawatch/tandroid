// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ oe7(xi7 xi7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                je7 je7Var = xi7Var.r5;
                if (tL_webBrowserSettings != null) {
                    xi7Var.s5 = tL_webBrowserSettings;
                    xi7Var.getNotificationCenter().k(dv7.W5, new Object[0]);
                }
                bm.r(je7Var);
                bm.g3(je7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    xi7Var.s5 = tL_webBrowserSettings;
                    xi7Var.getNotificationCenter().k(dv7.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
