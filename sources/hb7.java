// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class hb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ hb7(yg7 yg7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.e3(user, yg7Var.k1, true, null);
                break;
            case 1:
                yg7Var.h1.remove(Long.valueOf(user.id));
                break;
            default:
                yg7Var.getContactsController().a(user);
                break;
        }
    }
}
