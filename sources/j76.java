// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ j76(gw1 gw1Var, long j, TLRPC.Chat chat, byte b) {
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
                String str = LaunchActivity.D1;
                m41.b0(gw1Var).I(R.raw.stars_send, ii6.M0(2131744554, null), bm.V2(ii6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                m41.b0(gw1Var).I(R.raw.stars_send, ii6.M0(2131744554, null), bm.V2(ii6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
