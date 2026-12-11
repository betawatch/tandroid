// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class uc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ uc7(li7 li7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.f3(user, li7Var.m1, true, null);
                break;
            case 1:
                li7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                li7Var.getContactsController().a(user);
                break;
        }
    }
}
