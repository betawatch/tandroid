// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g51 b;

    public /* synthetic */ f51(g51 g51Var, byte b) {
        this.a = b;
        this.b = g51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g51 g51Var = this.b;
        switch (b) {
            case 0:
                g51Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = g51Var.a;
                disablepeerconnectedbot.peer = oj7.s1(i).j1(g51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                oj7.s1(i).Z3.edit().remove("dialog_botid" + g51Var.s).remove("dialog_boturl" + g51Var.s).remove("dialog_botflags" + g51Var.s).apply();
                uv7.f(i).k(82, Long.valueOf(g51Var.s));
                h51.a(i).f = false;
                break;
            default:
                v11.u(g51Var.getContext(), g51Var.y);
                break;
        }
    }
}
