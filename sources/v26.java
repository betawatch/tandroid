// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ v26(zv1 zv1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                d41.b0(zv1Var).I(R.raw.stars_send, nd6.M0(2131744619, null), hm.S2(nd6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                d41.b0(zv1Var).I(R.raw.stars_send, nd6.M0(2131744619, null), hm.S2(nd6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
