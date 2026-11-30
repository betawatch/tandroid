// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class m87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ m87(ce7 ce7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.f3(user, ce7Var.k1, true, null);
                break;
            case 1:
                ce7Var.h1.remove(Long.valueOf(user.id));
                break;
            default:
                ce7Var.getContactsController().a(user);
                break;
        }
    }
}
