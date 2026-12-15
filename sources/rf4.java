// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rf4(xf4 xf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = xf4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        xf4 xf4Var = this.b;
        switch (b) {
            case 0:
                xf4Var.f0(document, z);
                break;
            default:
                xf4Var.c0(document, z);
                break;
        }
    }
}
