// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class raa extends saa {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public raa(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // saa
    public final String a() {
        return on6.M0(2131754814, null);
    }

    @Override // saa
    public final String b() {
        return this.b.title;
    }

    @Override // saa
    public final void c(e eVar) {
        eVar.presentFragment(zw1.ka(-this.b.id));
    }

    @Override // saa
    public final void d(ImageReceiver imageReceiver) {
        ld0 ld0Var = new ld0((f6c) null);
        TLRPC.Chat chat = this.b;
        ld0Var.p(chat);
        imageReceiver.T(chat, ld0Var, null);
    }
}
