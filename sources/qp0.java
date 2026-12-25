// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ qp0(ndb ndbVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    LaunchActivity.R().showAsSheet(new jr0(-chat.id), wi0Var);
                    break;
                }
                break;
            default:
                ndb.h2(mkb.l0(chat, true));
                break;
        }
    }

    public /* synthetic */ qp0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
