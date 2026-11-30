// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class b0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ b0a(h0a h0aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.getNotificationCenter().k(36, encryptedChat);
                h0aVar.w(encryptedChat, null);
                break;
            case 1:
                h0aVar.getNotificationCenter().k(36, encryptedChat);
                h0aVar.w(encryptedChat, null);
                break;
            default:
                h0aVar.getNotificationCenter().k(36, encryptedChat);
                break;
        }
    }
}
