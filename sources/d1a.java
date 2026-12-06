// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class d1a extends e1a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // e1a
    public final String a() {
        return fg6.M0(2131754814, null);
    }

    @Override // e1a
    public final String b() {
        return this.b.title;
    }

    @Override // e1a
    public final void c(e eVar) {
        eVar.presentFragment(gw1.ga(-this.b.id));
    }

    @Override // e1a
    public final void d(ImageReceiver imageReceiver) {
        uc0 uc0Var = new uc0((nvb) null);
        TLRPC.Chat chat = this.b;
        uc0Var.p(chat);
        imageReceiver.U(chat, uc0Var, null);
    }
}
