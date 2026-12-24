// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ no1(zv1 zv1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.presentFragment(zv1.fa(user.id));
                break;
            default:
                zv1Var.Ba(user);
                break;
        }
    }
}
