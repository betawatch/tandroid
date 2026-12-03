// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ u46(bw1 bw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                b41.b0(bw1Var).I(R.raw.stars_send, of6.M0(2131744637, null), ol.T2(of6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                b41.b0(bw1Var).I(R.raw.stars_send, of6.M0(2131744637, null), ol.T2(of6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
