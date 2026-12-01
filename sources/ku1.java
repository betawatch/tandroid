// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ ku1(yu1 yu1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = yu1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        yu1 yu1Var = this.b;
        switch (b) {
            case 0:
                p31.b0(yu1Var.a).Q(R.raw.contact_check, 36, ve6.a0(null, null, 2131742386, chat.title)).k(true);
                break;
            case 1:
                yu1Var.n(chat);
                break;
            case 2:
                yu1Var.a(chat);
                break;
            default:
                yu1Var.a.za(chat);
                break;
        }
    }
}
