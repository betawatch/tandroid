// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o51 b;

    public /* synthetic */ n51(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                o51Var.b();
                break;
            case 1:
                ikd ikdVar = new ikd();
                int i = o51Var.a;
                ikdVar.peer = gj7.w1(i).n1(o51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(ikdVar, null);
                gj7.w1(i).c4.edit().remove("dialog_botid" + o51Var.s).remove("dialog_boturl" + o51Var.s).remove("dialog_botflags" + o51Var.s).apply();
                yv7.f(i).k(82, Long.valueOf(o51Var.s));
                p51.a(i).f = false;
                break;
            default:
                e21.u(o51Var.getContext(), o51Var.y);
                break;
        }
    }
}
