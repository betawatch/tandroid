// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ po1(bw1 bw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.presentFragment(bw1.ga(user.id));
                break;
            default:
                bw1Var.Ca(user);
                break;
        }
    }
}
