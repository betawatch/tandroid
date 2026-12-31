// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                fwd fwdVar = new fwd();
                int i = d51Var.a;
                fwdVar.peer = gg7.w1(i).n1(d51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(fwdVar, null);
                gg7.w1(i).c4.edit().remove("dialog_botid" + d51Var.s).remove("dialog_boturl" + d51Var.s).remove("dialog_botflags" + d51Var.s).apply();
                ws7.f(i).k(82, Long.valueOf(d51Var.s));
                e51.a(i).f = false;
                break;
            default:
                j4h.u(d51Var.getContext(), d51Var.y);
                break;
        }
    }
}
