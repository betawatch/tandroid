// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ena implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ ena(epa epaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                epaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                epaVar.c0(message.id);
                epaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                epaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
