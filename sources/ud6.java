// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ ud6(rx1 rx1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                x51.b0(rx1Var).I(R.raw.stars_send, qo6.M0(2131744447, null), an.X2(qo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                x51.b0(rx1Var).I(R.raw.stars_send, qo6.M0(2131744447, null), an.X2(qo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
