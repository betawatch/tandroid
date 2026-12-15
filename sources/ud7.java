// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ud7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ud7(lj7 lj7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.f3(user, lj7Var.m1, true, null);
                break;
            case 1:
                lj7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                lj7Var.getContactsController().a(user);
                break;
        }
    }
}
