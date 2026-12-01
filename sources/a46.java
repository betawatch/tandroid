// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ a46(ov1 ov1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                p31.b0(ov1Var).I(R.raw.stars_send, ue6.M0(2131744641, null), gl.T2(ue6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                p31.b0(ov1Var).I(R.raw.stars_send, ue6.M0(2131744641, null), gl.T2(ue6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
