// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class uy9 extends vy9 {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // vy9
    public final String a() {
        return ve6.M0(2131754814, null);
    }

    @Override // vy9
    public final String b() {
        return this.b.title;
    }

    @Override // vy9
    public final void c(e eVar) {
        eVar.presentFragment(ov1.fa(-this.b.id));
    }

    @Override // vy9
    public final void d(ImageReceiver imageReceiver) {
        bc0 bc0Var = new bc0((ysb) null);
        TLRPC.Chat chat = this.b;
        bc0Var.p(chat);
        imageReceiver.U(chat, bc0Var, null);
    }
}
