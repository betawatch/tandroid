// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ qc7(yg7 yg7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                nc7 nc7Var = yg7Var.n5;
                if (tL_webBrowserSettings != null) {
                    yg7Var.o5 = tL_webBrowserSettings;
                    yg7Var.getNotificationCenter().k(ds7.U5, new Object[0]);
                }
                ol.r(nc7Var);
                ol.e3(nc7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    yg7Var.o5 = tL_webBrowserSettings;
                    yg7Var.getNotificationCenter().k(ds7.U5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
