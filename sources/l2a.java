// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
