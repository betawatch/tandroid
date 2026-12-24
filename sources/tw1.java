// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ tw1(ix1 ix1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ix1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ix1 ix1Var = this.b;
        switch (b) {
            case 0:
                d61.b0(ix1Var.a).Q(R.raw.contact_check, 36, xo6.a0(null, null, 2131742179, chat.title)).k(true);
                break;
            case 1:
                ix1Var.l(chat);
                break;
            case 2:
                ix1Var.a(chat);
                break;
            default:
                ix1Var.a.Ha(chat);
                break;
        }
    }
}
