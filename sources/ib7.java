// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ib7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ib7(zg7 zg7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.e3(user, zg7Var.k1, true, null);
                break;
            case 1:
                zg7Var.h1.remove(Long.valueOf(user.id));
                break;
            default:
                zg7Var.getContactsController().a(user);
                break;
        }
    }
}
