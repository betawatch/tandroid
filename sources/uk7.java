// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class uk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ uk7(ep7 ep7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                qk7 qk7Var = ep7Var.u5;
                if (tL_webBrowserSettings != null) {
                    ep7Var.v5 = tL_webBrowserSettings;
                    ep7Var.getNotificationCenter().k(v18.W5, new Object[0]);
                }
                cm.r(qk7Var);
                cm.g3(qk7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    ep7Var.v5 = tL_webBrowserSettings;
                    ep7Var.getNotificationCenter().k(v18.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
