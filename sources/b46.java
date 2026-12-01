// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ b46(ov1 ov1Var, long j, TLRPC.Chat chat, byte b) {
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
                p31.b0(ov1Var).I(R.raw.stars_send, ve6.M0(2131744643, null), gl.T2(ve6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                p31.b0(ov1Var).I(R.raw.stars_send, ve6.M0(2131744643, null), gl.T2(ve6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
