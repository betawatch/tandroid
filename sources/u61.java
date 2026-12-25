// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_disablePeerConnectedBot;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v61 b;

    public /* synthetic */ u61(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                v61Var.b();
                break;
            case 1:
                TLMethod_account_disablePeerConnectedBot tLMethod_account_disablePeerConnectedBot = new TLMethod_account_disablePeerConnectedBot();
                int i = v61Var.a;
                tLMethod_account_disablePeerConnectedBot.peer = cq7.w1(i).n1(v61Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_disablePeerConnectedBot, null);
                cq7.w1(i).c4.edit().remove("dialog_botid" + v61Var.s).remove("dialog_boturl" + v61Var.s).remove("dialog_botflags" + v61Var.s).apply();
                v28.f(i).k(82, Long.valueOf(v61Var.s));
                w61.a(i).f = false;
                break;
            default:
                k31.u(v61Var.getContext(), v61Var.y);
                break;
        }
    }
}
