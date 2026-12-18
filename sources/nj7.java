// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ nj7(ep7 ep7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.f3(user, ep7Var.p1, true, null);
                break;
            case 1:
                ep7Var.m1.remove(Long.valueOf(user.id));
                break;
            default:
                ep7Var.getContactsController().a(user);
                break;
        }
    }
}
