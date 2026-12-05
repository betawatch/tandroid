// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ tb7(kh7 kh7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.f3(user, kh7Var.m1, true, null);
                break;
            case 1:
                kh7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                kh7Var.getContactsController().a(user);
                break;
        }
    }
}
