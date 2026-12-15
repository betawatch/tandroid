// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ rd7(ij7 ij7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.f3(user, ij7Var.m1, true, null);
                break;
            case 1:
                ij7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                ij7Var.getContactsController().a(user);
                break;
        }
    }
}
