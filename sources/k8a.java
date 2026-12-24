// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class k8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q8a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ k8a(q8a q8aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                q8aVar.getNotificationCenter().k(38, encryptedChat);
                q8aVar.w(encryptedChat, null);
                break;
            case 1:
                q8aVar.getNotificationCenter().k(38, encryptedChat);
                q8aVar.w(encryptedChat, null);
                break;
            default:
                q8aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
