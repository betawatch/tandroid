// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ lo1(cw1 cw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.presentFragment(cw1.ga(user.id));
                break;
            default:
                cw1Var.Ca(user);
                break;
        }
    }
}
