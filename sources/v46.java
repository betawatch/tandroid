// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ v46(bw1 bw1Var, long j, TLRPC.Chat chat, byte b) {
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
                b41.b0(bw1Var).I(R.raw.stars_send, pf6.M0(2131744637, null), ol.T2(pf6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                b41.b0(bw1Var).I(R.raw.stars_send, pf6.M0(2131744637, null), ol.T2(pf6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
