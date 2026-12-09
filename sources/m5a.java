// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class m5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ m5a(t5a t5aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                t5aVar.getNotificationCenter().k(38, encryptedChat);
                t5aVar.w(encryptedChat, null);
                break;
            case 1:
                t5aVar.getNotificationCenter().k(38, encryptedChat);
                t5aVar.w(encryptedChat, null);
                break;
            default:
                t5aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
