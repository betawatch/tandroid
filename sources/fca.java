// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fca extends gca {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fca(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // gca
    public final String a() {
        return xo6.M0(2131754814, null);
    }

    @Override // gca
    public final String b() {
        return this.b.title;
    }

    @Override // gca
    public final void c(e eVar) {
        eVar.presentFragment(yx1.na(-this.b.id));
    }

    @Override // gca
    public final void d(ImageReceiver imageReceiver) {
        le0 le0Var = new le0((h8c) null);
        TLRPC.Chat chat = this.b;
        le0Var.p(chat);
        imageReceiver.T(chat, le0Var, null);
    }
}
