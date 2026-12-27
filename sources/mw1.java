// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ mw1(bx1 bx1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = bx1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        bx1 bx1Var = this.b;
        switch (b) {
            case 0:
                x51.b0(bx1Var.a).Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131742182, chat.title)).k(true);
                break;
            case 1:
                bx1Var.k(chat);
                break;
            case 2:
                bx1Var.a(chat);
                break;
            default:
                bx1Var.a.La(chat);
                break;
        }
    }
}
