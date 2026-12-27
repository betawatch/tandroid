// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ak4(gk4 gk4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = gk4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        gk4 gk4Var = this.b;
        switch (b) {
            case 0:
                gk4Var.g0(document, z);
                break;
            default:
                gk4Var.d0(document, z);
                break;
        }
    }
}
