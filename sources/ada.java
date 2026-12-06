// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ada implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vea b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ ada(vea veaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                veaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                veaVar.c0(message.id);
                veaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                veaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
