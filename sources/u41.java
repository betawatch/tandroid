// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                disablepeerconnectedbot.peer = zg7.s1(i).j1(v41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                zg7.s1(i).X3.edit().remove("dialog_botid" + v41Var.s).remove("dialog_boturl" + v41Var.s).remove("dialog_botflags" + v41Var.s).apply();
                es7.f(i).k(80, Long.valueOf(v41Var.s));
                w41.a(i).f = false;
                break;
            default:
                k11.u(v41Var.getContext(), v41Var.y);
                break;
        }
    }
}
