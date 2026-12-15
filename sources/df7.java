// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class df7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ df7(mj7 mj7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                ye7 ye7Var = mj7Var.r5;
                if (tL_webBrowserSettings != null) {
                    mj7Var.s5 = tL_webBrowserSettings;
                    mj7Var.getNotificationCenter().k(sv7.W5, new Object[0]);
                }
                bm.r(ye7Var);
                bm.g3(ye7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    mj7Var.s5 = tL_webBrowserSettings;
                    mj7Var.getNotificationCenter().k(sv7.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
