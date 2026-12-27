// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class nfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfa b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ nfa(tfa tfaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                tfaVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                tfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                tfaVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                tfaVar.getMessagesStorage().b2(tL_encryptedChatDiscarded);
                tfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
