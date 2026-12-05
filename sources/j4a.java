// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class j4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ j4a(p4a p4aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                p4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                p4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p4aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                p4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
