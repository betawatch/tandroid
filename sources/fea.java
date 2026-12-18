// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lea b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ fea(lea leaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                leaVar.getNotificationCenter().k(38, encryptedChat);
                leaVar.w(encryptedChat, null);
                break;
            case 1:
                leaVar.getNotificationCenter().k(38, encryptedChat);
                leaVar.w(encryptedChat, null);
                break;
            default:
                leaVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
