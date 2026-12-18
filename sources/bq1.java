// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ bq1(zw1 zw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.presentFragment(zw1.ka(user.id));
                break;
            default:
                zw1Var.Ga(user);
                break;
        }
    }
}
