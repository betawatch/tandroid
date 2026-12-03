// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ rc7(ah7 ah7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    ah7Var.q5 = tL_webBrowserSettings;
                    ah7Var.getNotificationCenter().k(es7.U5, new Object[0]);
                    break;
                }
                break;
            default:
                oc7 oc7Var = ah7Var.p5;
                if (tL_webBrowserSettings != null) {
                    ah7Var.q5 = tL_webBrowserSettings;
                    ah7Var.getNotificationCenter().k(es7.U5, new Object[0]);
                }
                pl.r(oc7Var);
                pl.f3(oc7Var, 3600010L);
                break;
        }
    }
}
