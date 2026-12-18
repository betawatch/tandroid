// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ sma(noa noaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                noaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                noaVar.c0(message.id);
                noaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                noaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
