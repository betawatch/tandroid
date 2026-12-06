// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class id7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ TL_account.TL_webBrowserSettings c;

    public /* synthetic */ id7(qh7 qh7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                ed7 ed7Var = qh7Var.r5;
                if (tL_webBrowserSettings != null) {
                    qh7Var.s5 = tL_webBrowserSettings;
                    qh7Var.getNotificationCenter().k(yt7.W5, new Object[0]);
                }
                ul.r(ed7Var);
                ul.f3(ed7Var, 3600010L);
                break;
            default:
                if (tL_webBrowserSettings != null) {
                    qh7Var.s5 = tL_webBrowserSettings;
                    qh7Var.getNotificationCenter().k(yt7.W5, new Object[0]);
                    break;
                }
                break;
        }
    }
}
