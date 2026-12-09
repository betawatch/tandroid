// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ cda(qfa qfaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.getMessagesController().Z3(updates, false);
                bm.f3(new qda(qfaVar, message, z, (byte) 1));
                break;
            default:
                qfaVar.getMessagesController().Z3(updates, false);
                bm.f3(new qda(qfaVar, message, z, (byte) 0));
                break;
        }
    }
}
