// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q61 b;

    public /* synthetic */ p61(q61 q61Var, byte b) {
        this.a = b;
        this.b = q61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q61 q61Var = this.b;
        switch (b) {
            case 0:
                q61Var.b();
                break;
            case 1:
                qqc qqcVar = new qqc();
                int i = q61Var.a;
                qqcVar.peer = wp7.w1(i).n1(q61Var.s);
                ConnectionsManager.getInstance(i).sendRequest(qqcVar, null);
                wp7.w1(i).c4.edit().remove("dialog_botid" + q61Var.s).remove("dialog_boturl" + q61Var.s).remove("dialog_botflags" + q61Var.s).apply();
                q28.f(i).k(82, Long.valueOf(q61Var.s));
                r61.a(i).f = false;
                break;
            default:
                f31.u(q61Var.getContext(), q61Var.y);
                break;
        }
    }
}
