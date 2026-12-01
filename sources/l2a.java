// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class l2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ l2a(r2a r2aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                r2aVar.getNotificationCenter().k(36, encryptedChat);
                r2aVar.w(encryptedChat, null);
                break;
            case 1:
                r2aVar.getNotificationCenter().k(36, encryptedChat);
                r2aVar.w(encryptedChat, null);
                break;
            default:
                r2aVar.getNotificationCenter().k(36, encryptedChat);
                break;
        }
    }
}
