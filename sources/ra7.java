// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ra7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ ra7(ye7 ye7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                oa7 oa7Var = ye7Var.o5;
                if (tL_webBrowserSettings != null) {
                    ye7Var.p5 = tL_webBrowserSettings;
                    ye7Var.getNotificationCenter().k(op7.U5, new Object[0]);
                }
                hm.r(oa7Var);
                hm.d3(oa7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    ye7Var.p5 = tL_webBrowserSettings;
                    ye7Var.getNotificationCenter().k(op7.U5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
