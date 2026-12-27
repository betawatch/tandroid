// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r61 b;

    public /* synthetic */ q61(r61 r61Var, byte b) {
        this.a = b;
        this.b = r61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r61 r61Var = this.b;
        switch (b) {
            case 0:
                r61Var.b();
                break;
            case 1:
                yrc yrcVar = new yrc();
                int i = r61Var.a;
                yrcVar.peer = kq7.w1(i).n1(r61Var.s);
                ConnectionsManager.getInstance(i).sendRequest(yrcVar, null);
                kq7.w1(i).c4.edit().remove("dialog_botid" + r61Var.s).remove("dialog_boturl" + r61Var.s).remove("dialog_botflags" + r61Var.s).apply();
                e38.f(i).k(82, Long.valueOf(r61Var.s));
                s61.a(i).f = false;
                break;
            default:
                g31.u(r61Var.getContext(), r61Var.y);
                break;
        }
    }
}
