// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ o97(ef7 ef7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.f3(user, ef7Var.k1, true, null);
                break;
            case 1:
                ef7Var.h1.remove(Long.valueOf(user.id));
                break;
            default:
                ef7Var.getContactsController().a(user);
                break;
        }
    }
}
