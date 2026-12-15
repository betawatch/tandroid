// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class p6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ p6a(v6a v6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                v6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                v6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                v6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                v6aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                v6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
