// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class nea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uea b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ nea(uea ueaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = ueaVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        uea ueaVar = this.b;
        switch (b) {
            case 0:
                ueaVar.getNotificationCenter().k(38, encryptedChat);
                ueaVar.w(encryptedChat, null);
                break;
            case 1:
                ueaVar.getNotificationCenter().k(38, encryptedChat);
                ueaVar.w(encryptedChat, null);
                break;
            default:
                ueaVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
