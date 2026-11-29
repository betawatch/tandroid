// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class j0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ j0a(p0a p0aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.getNotificationCenter().k(36, encryptedChat);
                p0aVar.w(encryptedChat, null);
                break;
            case 1:
                p0aVar.getNotificationCenter().k(36, encryptedChat);
                p0aVar.w(encryptedChat, null);
                break;
            default:
                p0aVar.getNotificationCenter().k(36, encryptedChat);
                break;
        }
    }
}
