// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class lca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kea b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ lca(kea keaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.c0(message.id);
                keaVar.h0(message.id, z);
                break;
            case 1:
                keaVar.c0(message.id);
                keaVar.h0(message.id, z);
                break;
            default:
                keaVar.f0(message, z);
                break;
        }
    }
}
