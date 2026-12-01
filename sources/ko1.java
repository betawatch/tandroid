// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                ov1Var.presentFragment(ov1.fa(user.id));
                break;
            default:
                ov1Var.Ba(user);
                break;
        }
    }
}
