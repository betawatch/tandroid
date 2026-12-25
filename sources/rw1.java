// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ rw1(gx1 gx1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = gx1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        gx1 gx1Var = this.b;
        switch (b) {
            case 0:
                b61.b0(gx1Var.a).Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131742182, chat.title)).k(true);
                break;
            case 1:
                gx1Var.l(chat);
                break;
            case 2:
                gx1Var.a(chat);
                break;
            default:
                gx1Var.a.Ia(chat);
                break;
        }
    }
}
