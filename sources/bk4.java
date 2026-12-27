// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class bk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ bk4(hk4 hk4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = hk4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                hk4Var.g0(document, z);
                break;
            default:
                hk4Var.d0(document, z);
                break;
        }
    }
}
