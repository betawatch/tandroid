// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class pca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kea b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ pca(kea keaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                keaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                keaVar.c0(message.id);
                keaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                keaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
