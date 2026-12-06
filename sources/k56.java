// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ k56(gw1 gw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                h41.b0(gw1Var).I(R.raw.stars_send, fg6.M0(2131744593, null), ul.U2(fg6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                h41.b0(gw1Var).I(R.raw.stars_send, fg6.M0(2131744593, null), ul.U2(fg6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
