// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
