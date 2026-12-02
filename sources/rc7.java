// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ rc7(zg7 zg7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                oc7 oc7Var = zg7Var.n5;
                if (tL_webBrowserSettings != null) {
                    zg7Var.o5 = tL_webBrowserSettings;
                    zg7Var.getNotificationCenter().k(es7.U5, new Object[0]);
                }
                ol.r(oc7Var);
                ol.e3(oc7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    zg7Var.o5 = tL_webBrowserSettings;
                    zg7Var.getNotificationCenter().k(es7.U5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
