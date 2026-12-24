// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ufa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bga b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ ufa(bga bgaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                bgaVar.getNotificationCenter().k(38, encryptedChat);
                bgaVar.w(encryptedChat, null);
                break;
            case 1:
                bgaVar.getNotificationCenter().k(38, encryptedChat);
                bgaVar.w(encryptedChat, null);
                break;
            default:
                bgaVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
