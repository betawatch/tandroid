// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class pd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ pd4(vd4 vd4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = vd4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        vd4 vd4Var = this.b;
        switch (b) {
            case 0:
                vd4Var.f0(document, z);
                break;
            default:
                vd4Var.c0(document, z);
                break;
        }
    }
}
