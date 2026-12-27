// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ tq1(qx1 qx1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.presentFragment(qx1.ra(user.id));
                break;
            default:
                qx1Var.Na(user);
                break;
        }
    }
}
