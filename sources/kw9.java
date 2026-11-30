// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class kw9 extends lw9 {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // lw9
    public final String a() {
        return sc6.M0(2131754814, null);
    }

    @Override // lw9
    public final String b() {
        return this.b.title;
    }

    @Override // lw9
    public final void c(e eVar) {
        eVar.presentFragment(cv1.ga(-this.b.id));
    }

    @Override // lw9
    public final void d(ImageReceiver imageReceiver) {
        rb0 rb0Var = new rb0((kqb) null);
        TLRPC.Chat chat = this.b;
        rb0Var.p(chat);
        imageReceiver.U(chat, rb0Var, null);
    }
}
