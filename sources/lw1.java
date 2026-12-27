// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ lw1(ax1 ax1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ax1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ax1 ax1Var = this.b;
        switch (b) {
            case 0:
                w51.b0(ax1Var.a).Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131742182, chat.title)).k(true);
                break;
            case 1:
                ax1Var.k(chat);
                break;
            case 2:
                ax1Var.a(chat);
                break;
            default:
                ax1Var.a.La(chat);
                break;
        }
    }
}
