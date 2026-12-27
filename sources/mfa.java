// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class mfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfa b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ mfa(tfa tfaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                tfaVar.getNotificationCenter().k(38, encryptedChat);
                tfaVar.w(encryptedChat, null);
                break;
            case 1:
                tfaVar.getNotificationCenter().k(38, encryptedChat);
                tfaVar.w(encryptedChat, null);
                break;
            default:
                tfaVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
