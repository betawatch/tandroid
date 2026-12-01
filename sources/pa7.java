// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class pa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ pa7(fg7 fg7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.f3(user, fg7Var.k1, true, null);
                break;
            case 1:
                fg7Var.h1.remove(Long.valueOf(user.id));
                break;
            default:
                fg7Var.getContactsController().a(user);
                break;
        }
    }
}
