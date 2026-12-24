// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class eoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ eoa(eqa eqaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                eqaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                eqaVar.c0(message.id);
                eqaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                eqaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
