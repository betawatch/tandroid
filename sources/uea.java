// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class uea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bfa b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ uea(bfa bfaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                bfaVar.getNotificationCenter().k(38, encryptedChat);
                bfaVar.w(encryptedChat, null);
                break;
            case 1:
                bfaVar.getNotificationCenter().k(38, encryptedChat);
                bfaVar.w(encryptedChat, null);
                break;
            default:
                bfaVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
