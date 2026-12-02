// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class lz9 extends mz9 {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // mz9
    public final String a() {
        return pf6.M0(2131754814, null);
    }

    @Override // mz9
    public final String b() {
        return this.b.title;
    }

    @Override // mz9
    public final void c(e eVar) {
        eVar.presentFragment(bw1.ga(-this.b.id));
    }

    @Override // mz9
    public final void d(ImageReceiver imageReceiver) {
        oc0 oc0Var = new oc0((stb) null);
        TLRPC.Chat chat = this.b;
        oc0Var.p(chat);
        imageReceiver.U(chat, oc0Var, null);
    }
}
