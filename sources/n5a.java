// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class n5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ n5a(t5a t5aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                t5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                t5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t5aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                t5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
