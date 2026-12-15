// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class b3a extends c3a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // c3a
    public final String a() {
        return ki6.M0(2131754814, null);
    }

    @Override // c3a
    public final String b() {
        return this.b.title;
    }

    @Override // c3a
    public final void c(e eVar) {
        eVar.presentFragment(gw1.da(-this.b.id));
    }

    @Override // c3a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((cyb) null);
        TLRPC.Chat chat = this.b;
        ad0Var.p(chat);
        imageReceiver.U(chat, ad0Var, null);
    }
}
