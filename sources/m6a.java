// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class m6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ m6a(s6a s6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                s6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                s6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                s6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                s6aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                s6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
