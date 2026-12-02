// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class saa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oca b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ saa(oca ocaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                ocaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ocaVar.c0(message.id);
                ocaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                ocaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
