// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v41 b;

    public /* synthetic */ u41(v41 v41Var, byte b) {
        this.a = b;
        this.b = v41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v41 v41Var = this.b;
        switch (b) {
            case 0:
                v41Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = v41Var.a;
                disablepeerconnectedbot.peer = yg7.s1(i).j1(v41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                yg7.s1(i).X3.edit().remove("dialog_botid" + v41Var.s).remove("dialog_boturl" + v41Var.s).remove("dialog_botflags" + v41Var.s).apply();
                ds7.f(i).k(80, Long.valueOf(v41Var.s));
                w41.a(i).f = false;
                break;
            default:
                k11.u(v41Var.getContext(), v41Var.y);
                break;
        }
    }
}
