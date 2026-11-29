// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class uw9 extends vw9 {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // vw9
    public final String a() {
        return nd6.M0(2131754814, null);
    }

    @Override // vw9
    public final String b() {
        return this.b.title;
    }

    @Override // vw9
    public final void c(e eVar) {
        eVar.presentFragment(zv1.ha(-this.b.id));
    }

    @Override // vw9
    public final void d(ImageReceiver imageReceiver) {
        rc0 rc0Var = new rc0((wqb) null);
        TLRPC.Chat chat = this.b;
        rc0Var.p(chat);
        imageReceiver.U(chat, rc0Var, null);
    }
}
