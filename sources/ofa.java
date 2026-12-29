// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ofa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ ofa(oha ohaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                ohaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ohaVar.c0(message.id);
                ohaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                ohaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
