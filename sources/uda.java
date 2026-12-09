// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class uda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ uda(qfa qfaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                qfaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                qfaVar.c0(message.id);
                qfaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                qfaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
