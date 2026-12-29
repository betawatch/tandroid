// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class o51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p51 b;

    public /* synthetic */ o51(p51 p51Var, byte b) {
        this.a = b;
        this.b = p51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p51 p51Var = this.b;
        switch (b) {
            case 0:
                p51Var.b();
                break;
            case 1:
                dnd dndVar = new dnd();
                int i = p51Var.a;
                dndVar.peer = mk7.w1(i).n1(p51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(dndVar, null);
                mk7.w1(i).c4.edit().remove("dialog_botid" + p51Var.s).remove("dialog_boturl" + p51Var.s).remove("dialog_botflags" + p51Var.s).apply();
                ex7.f(i).k(82, Long.valueOf(p51Var.s));
                q51.a(i).f = false;
                break;
            default:
                f21.u(p51Var.getContext(), p51Var.y);
                break;
        }
    }
}
