// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class gba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cda b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ gba(cda cdaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                cdaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                cdaVar.c0(message.id);
                cdaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                cdaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
