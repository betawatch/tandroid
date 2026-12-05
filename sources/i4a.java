// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class i4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ i4a(p4a p4aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                p4aVar.getNotificationCenter().k(38, encryptedChat);
                p4aVar.w(encryptedChat, null);
                break;
            case 1:
                p4aVar.getNotificationCenter().k(38, encryptedChat);
                p4aVar.w(encryptedChat, null);
                break;
            default:
                p4aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
