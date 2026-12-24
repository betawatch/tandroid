// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_disablePeerConnectedBot;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;

    public /* synthetic */ c51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                d51Var.b();
                break;
            case 1:
                TLMethod_account_disablePeerConnectedBot tLMethod_account_disablePeerConnectedBot = new TLMethod_account_disablePeerConnectedBot();
                int i = d51Var.a;
                tLMethod_account_disablePeerConnectedBot.peer = pk7.u1(i).l1(d51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_disablePeerConnectedBot, null);
                pk7.u1(i).Z3.edit().remove("dialog_botid" + d51Var.s).remove("dialog_boturl" + d51Var.s).remove("dialog_botflags" + d51Var.s).apply();
                xw7.f(i).k(82, Long.valueOf(d51Var.s));
                e51.a(i).f = false;
                break;
            default:
                s11.u(d51Var.getContext(), d51Var.y);
                break;
        }
    }
}
