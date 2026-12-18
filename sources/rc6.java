// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ rc6(zw1 zw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                d51.b0(zw1Var).I(R.raw.stars_send, on6.M0(2131744518, null), cm.V2(on6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                d51.b0(zw1Var).I(R.raw.stars_send, on6.M0(2131744518, null), cm.V2(on6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
