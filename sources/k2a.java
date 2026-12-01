// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class k2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ k2a(q2a q2aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                q2aVar.getNotificationCenter().k(36, encryptedChat);
                q2aVar.w(encryptedChat, null);
                break;
            case 1:
                q2aVar.getNotificationCenter().k(36, encryptedChat);
                q2aVar.w(encryptedChat, null);
                break;
            default:
                q2aVar.getNotificationCenter().k(36, encryptedChat);
                break;
        }
    }
}
