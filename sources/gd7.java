// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ gd7(xi7 xi7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.f3(user, xi7Var.m1, true, null);
                break;
            case 1:
                xi7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                xi7Var.getContactsController().a(user);
                break;
        }
    }
}
