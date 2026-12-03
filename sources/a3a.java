// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class a3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ a3a(g3a g3aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                g3aVar.getNotificationCenter().k(36, encryptedChat);
                g3aVar.w(encryptedChat, null);
                break;
            case 1:
                g3aVar.getNotificationCenter().k(36, encryptedChat);
                g3aVar.w(encryptedChat, null);
                break;
            default:
                g3aVar.getNotificationCenter().k(36, encryptedChat);
                break;
        }
    }
}
