// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t6a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ m6a(t6a t6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                t6aVar.getNotificationCenter().k(38, encryptedChat);
                t6aVar.w(encryptedChat, null);
                break;
            case 1:
                t6aVar.getNotificationCenter().k(38, encryptedChat);
                t6aVar.w(encryptedChat, null);
                break;
            default:
                t6aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
