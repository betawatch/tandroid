// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ sd6(qx1 qx1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                w51.b0(qx1Var).I(R.raw.stars_send, oo6.M0(2131744447, null), an.X2(oo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                w51.b0(qx1Var).I(R.raw.stars_send, oo6.M0(2131744447, null), an.X2(oo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
