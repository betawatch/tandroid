// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        return qf6.M0(2131754814, null);
    }

    @Override // mz9
    public final String b() {
        return this.b.title;
    }

    @Override // mz9
    public final void c(e eVar) {
        eVar.presentFragment(cw1.ga(-this.b.id));
    }

    @Override // mz9
    public final void d(ImageReceiver imageReceiver) {
        pc0 pc0Var = new pc0((stb) null);
        TLRPC.Chat chat = this.b;
        pc0Var.p(chat);
        imageReceiver.U(chat, pc0Var, null);
    }
}
