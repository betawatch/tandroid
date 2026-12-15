// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ l6a(s6a s6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                s6aVar.getNotificationCenter().k(38, encryptedChat);
                s6aVar.w(encryptedChat, null);
                break;
            case 1:
                s6aVar.getNotificationCenter().k(38, encryptedChat);
                s6aVar.w(encryptedChat, null);
                break;
            default:
                s6aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
