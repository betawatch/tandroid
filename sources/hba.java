// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class hba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ hba(dda ddaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                ddaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ddaVar.c0(message.id);
                ddaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                ddaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
