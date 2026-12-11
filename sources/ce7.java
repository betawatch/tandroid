// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ ce7(li7 li7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                xd7 xd7Var = li7Var.r5;
                if (tL_webBrowserSettings != null) {
                    li7Var.s5 = tL_webBrowserSettings;
                    li7Var.getNotificationCenter().k(ru7.W5, new Object[0]);
                }
                am.r(xd7Var);
                am.g3(xd7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    li7Var.s5 = tL_webBrowserSettings;
                    li7Var.getNotificationCenter().k(ru7.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
