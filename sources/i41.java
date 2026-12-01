// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j41 b;

    public /* synthetic */ i41(j41 j41Var, byte b) {
        this.a = b;
        this.b = j41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j41 j41Var = this.b;
        switch (b) {
            case 0:
                j41Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = j41Var.a;
                disablepeerconnectedbot.peer = fg7.s1(i).j1(j41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                fg7.s1(i).X3.edit().remove("dialog_botid" + j41Var.s).remove("dialog_boturl" + j41Var.s).remove("dialog_botflags" + j41Var.s).apply();
                or7.f(i).k(80, Long.valueOf(j41Var.s));
                k41.a(i).f = false;
                break;
            default:
                y01.u(j41Var.getContext(), j41Var.y);
                break;
        }
    }
}
