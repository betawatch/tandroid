// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class dm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ dm7(pq7 pq7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    pq7Var.w5 = tL_webBrowserSettings;
                    pq7Var.getNotificationCenter().k(j38.a6, new Object[0]);
                    break;
                }
                break;
            default:
                cm7 cm7Var = pq7Var.v5;
                if (tL_webBrowserSettings != null) {
                    pq7Var.w5 = tL_webBrowserSettings;
                    pq7Var.getNotificationCenter().k(j38.a6, new Object[0]);
                }
                cn.r(cm7Var);
                cn.h3(cm7Var, 3600010L);
                break;
        }
    }
}
