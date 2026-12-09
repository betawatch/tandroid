// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ bf4(hf4 hf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                hf4Var.f0(document, z);
                break;
            default:
                hf4Var.c0(document, z);
                break;
        }
    }
}
