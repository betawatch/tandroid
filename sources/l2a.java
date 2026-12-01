// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ l2a(q2a q2aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                q2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                q2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
            default:
                q2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                q2aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                q2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
        }
    }
}
