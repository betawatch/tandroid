// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ap1(kw1 kw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.presentFragment(kw1.ga(user.id));
                break;
            default:
                kw1Var.Ca(user);
                break;
        }
    }
}
