// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class te4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ te4(ze4 ze4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ze4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ze4 ze4Var = this.b;
        switch (b) {
            case 0:
                ze4Var.f0(document, z);
                break;
            default:
                ze4Var.c0(document, z);
                break;
        }
    }
}
