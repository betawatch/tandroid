// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class p1a extends q1a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // q1a
    public final String a() {
        return jh6.M0(2131754814, null);
    }

    @Override // q1a
    public final String b() {
        return this.b.title;
    }

    @Override // q1a
    public final void c(e eVar) {
        eVar.presentFragment(hw1.ha(-this.b.id));
    }

    @Override // q1a
    public final void d(ImageReceiver imageReceiver) {
        zc0 zc0Var = new zc0((ewb) null);
        TLRPC.Chat chat = this.b;
        zc0Var.p(chat);
        imageReceiver.U(chat, zc0Var, null);
    }
}
