// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ida implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ ida(qfa qfaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                qfaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
