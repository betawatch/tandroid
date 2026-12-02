// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
