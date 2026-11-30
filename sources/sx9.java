// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class sx9 extends tx9 {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // tx9
    public final String a() {
        return xd6.M0(2131754814, null);
    }

    @Override // tx9
    public final String b() {
        return this.b.title;
    }

    @Override // tx9
    public final void c(e eVar) {
        eVar.presentFragment(cv1.fa(-this.b.id));
    }

    @Override // tx9
    public final void d(ImageReceiver imageReceiver) {
        rb0 rb0Var = new rb0((trb) null);
        TLRPC.Chat chat = this.b;
        rb0Var.p(chat);
        imageReceiver.U(chat, rb0Var, null);
    }
}
