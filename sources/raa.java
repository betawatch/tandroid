// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class raa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nca b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ raa(nca ncaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                ncaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ncaVar.c0(message.id);
                ncaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                ncaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
