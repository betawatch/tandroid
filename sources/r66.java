// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ r66(kw1 kw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                m41.b0(kw1Var).I(R.raw.stars_send, kh6.M0(2131744584, null), bm.V2(kh6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                m41.b0(kw1Var).I(R.raw.stars_send, kh6.M0(2131744584, null), bm.V2(kh6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
