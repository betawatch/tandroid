// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class v2a extends w2a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // w2a
    public final String a() {
        return fi6.M0(2131754814, null);
    }

    @Override // w2a
    public final String b() {
        return this.b.title;
    }

    @Override // w2a
    public final void c(e eVar) {
        eVar.presentFragment(gw1.da(-this.b.id));
    }

    @Override // w2a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((rxb) null);
        TLRPC.Chat chat = this.b;
        ad0Var.p(chat);
        imageReceiver.U(chat, ad0Var, null);
    }
}
