// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class lea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tga b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ lea(tga tgaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                tgaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
