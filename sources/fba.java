// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fba extends gba {
    public final /* synthetic */ TLRPC.Chat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fba(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override // gba
    public final String a() {
        return uo6.M0(2131754814, null);
    }

    @Override // gba
    public final String b() {
        return this.b.title;
    }

    @Override // gba
    public final void c(e eVar) {
        eVar.presentFragment(wx1.oa(-this.b.id));
    }

    @Override // gba
    public final void d(ImageReceiver imageReceiver) {
        le0 le0Var = new le0((z6c) null);
        TLRPC.Chat chat = this.b;
        le0Var.p(chat);
        imageReceiver.T(chat, le0Var, null);
    }
}
