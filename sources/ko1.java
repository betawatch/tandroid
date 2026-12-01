// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ko1(ov1 ov1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.presentFragment(ov1.ga(user.id));
                break;
            default:
                ov1Var.Ca(user);
                break;
        }
    }
}
