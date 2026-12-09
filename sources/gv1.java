// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ gv1(uv1 uv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = uv1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        uv1 uv1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(uv1Var.a).Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131742327, chat.title)).k(true);
                break;
            case 1:
                uv1Var.l(chat);
                break;
            case 2:
                uv1Var.a(chat);
                break;
            default:
                uv1Var.a.Aa(chat);
                break;
        }
    }
}
