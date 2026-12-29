// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ m7a(t7a t7aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                t7aVar.getNotificationCenter().k(38, encryptedChat);
                t7aVar.w(encryptedChat, null);
                break;
            case 1:
                t7aVar.getNotificationCenter().k(38, encryptedChat);
                t7aVar.w(encryptedChat, null);
                break;
            default:
                t7aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
