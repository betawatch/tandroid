// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class je4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ je4(pe4 pe4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = pe4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                pe4Var.f0(document, z);
                break;
            default:
                pe4Var.c0(document, z);
                break;
        }
    }
}
