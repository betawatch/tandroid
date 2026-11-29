// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class i97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ i97(ye7 ye7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.g3(user, ye7Var.k1, true, null);
                break;
            case 1:
                ye7Var.h1.remove(Long.valueOf(user.id));
                break;
            default:
                ye7Var.getContactsController().a(user);
                break;
        }
    }
}
