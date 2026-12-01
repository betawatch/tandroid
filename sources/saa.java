// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
