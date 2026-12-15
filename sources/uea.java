// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class uea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ uea(qga qgaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                qgaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                qgaVar.c0(message.id);
                qgaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                qgaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
