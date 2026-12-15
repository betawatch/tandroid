// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class rea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ rea(nga ngaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                ngaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ngaVar.c0(message.id);
                ngaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                ngaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
