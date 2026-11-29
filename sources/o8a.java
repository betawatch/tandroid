// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class o8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ o8a(jaa jaaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                jaaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                jaaVar.c0(message.id);
                jaaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                jaaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
