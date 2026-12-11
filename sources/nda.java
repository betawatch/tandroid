// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class nda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ifa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ nda(ifa ifaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                ifaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ifaVar.c0(message.id);
                ifaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                ifaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
