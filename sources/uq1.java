// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ uq1(rx1 rx1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.presentFragment(rx1.ra(user.id));
                break;
            default:
                rx1Var.Na(user);
                break;
        }
    }
}
