// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class h8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ h8a(eaa eaaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                eaaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                eaaVar.c0(message.id);
                eaaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                eaaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
