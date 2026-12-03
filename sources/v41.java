// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ v41(w41 w41Var, byte b) {
        this.a = b;
        this.b = w41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w41 w41Var = this.b;
        switch (b) {
            case 0:
                w41Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = w41Var.a;
                disablepeerconnectedbot.peer = ah7.s1(i).j1(w41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                ah7.s1(i).Z3.edit().remove("dialog_botid" + w41Var.s).remove("dialog_boturl" + w41Var.s).remove("dialog_botflags" + w41Var.s).apply();
                es7.f(i).k(80, Long.valueOf(w41Var.s));
                x41.a(i).f = false;
                break;
            default:
                l11.u(w41Var.getContext(), w41Var.y);
                break;
        }
    }
}
