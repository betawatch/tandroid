// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ik7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ik7(cq7 cq7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.k3(user, cq7Var.p1, true, null);
                break;
            case 1:
                cq7Var.m1.remove(Long.valueOf(user.id));
                break;
            default:
                cq7Var.getContactsController().a(user);
                break;
        }
    }
}
