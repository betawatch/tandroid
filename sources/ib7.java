// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ib7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ib7(ah7 ah7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.f3(user, ah7Var.m1, true, null);
                break;
            case 1:
                ah7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                ah7Var.getContactsController().a(user);
                break;
        }
    }
}
