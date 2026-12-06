// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class bc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ bc7(qh7 qh7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.f3(user, qh7Var.m1, true, null);
                break;
            case 1:
                qh7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                qh7Var.getContactsController().a(user);
                break;
        }
    }
}
