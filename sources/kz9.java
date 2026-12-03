// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class kz9 extends lz9 {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // lz9
    public final String a() {
        return of6.M0(2131754814, null);
    }

    @Override // lz9
    public final String b() {
        return this.b.title;
    }

    @Override // lz9
    public final void c(e eVar) {
        eVar.presentFragment(bw1.ga(-this.b.id));
    }

    @Override // lz9
    public final void d(ImageReceiver imageReceiver) {
        oc0 oc0Var = new oc0((rtb) null);
        TLRPC.Chat chat = this.b;
        oc0Var.p(chat);
        imageReceiver.U(chat, oc0Var, null);
    }
}
