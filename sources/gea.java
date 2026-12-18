// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lea b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ gea(lea leaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                leaVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                leaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                leaVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                leaVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                leaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
