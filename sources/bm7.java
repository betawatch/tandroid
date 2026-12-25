// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class bm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ bm7(cq7 cq7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    cq7Var.w5 = tL_webBrowserSettings;
                    cq7Var.getNotificationCenter().k(v28.a6, new Object[0]);
                    break;
                }
                break;
            default:
                ml7 ml7Var = cq7Var.v5;
                if (tL_webBrowserSettings != null) {
                    cq7Var.w5 = tL_webBrowserSettings;
                    cq7Var.getNotificationCenter().k(v28.a6, new Object[0]);
                }
                cn.r(ml7Var);
                cn.h3(ml7Var, 3600010L);
                break;
        }
    }
}
