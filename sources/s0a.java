// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class s0a extends t0a {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // t0a
    public final String a() {
        return ag6.M0(2131754814, null);
    }

    @Override // t0a
    public final String b() {
        return this.b.title;
    }

    @Override // t0a
    public final void c(e eVar) {
        eVar.presentFragment(bw1.ga(-this.b.id));
    }

    @Override // t0a
    public final void d(ImageReceiver imageReceiver) {
        pc0 pc0Var = new pc0((hvb) null);
        TLRPC.Chat chat = this.b;
        pc0Var.p(chat);
        imageReceiver.U(chat, pc0Var, null);
    }
}
