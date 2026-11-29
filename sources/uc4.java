// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class uc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ uc4(ad4 ad4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ad4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ad4 ad4Var = this.b;
        switch (b) {
            case 0:
                ad4Var.d0(document, z);
                break;
            default:
                ad4Var.a0(document, z);
                break;
        }
    }
}
