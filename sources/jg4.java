// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class jg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ jg4(og4 og4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = og4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        og4 og4Var = this.b;
        switch (b) {
            case 0:
                og4Var.g0(document, z);
                break;
            default:
                og4Var.d0(document, z);
                break;
        }
    }
}
