// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b51 b;

    public /* synthetic */ a51(b51 b51Var, byte b) {
        this.a = b;
        this.b = b51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b51 b51Var = this.b;
        switch (b) {
            case 0:
                b51Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = b51Var.a;
                disablepeerconnectedbot.peer = qh7.s1(i).j1(b51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                qh7.s1(i).Z3.edit().remove("dialog_botid" + b51Var.s).remove("dialog_boturl" + b51Var.s).remove("dialog_botflags" + b51Var.s).apply();
                yt7.f(i).k(82, Long.valueOf(b51Var.s));
                c51.a(i).f = false;
                break;
            default:
                q11.u(b51Var.getContext(), b51Var.y);
                break;
        }
    }
}
