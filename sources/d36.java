// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ d36(cv1 cv1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                e31.b0(cv1Var).I(R.raw.stars_send, xd6.M0(2131744643, null), hl.T2(xd6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                e31.b0(cv1Var).I(R.raw.stars_send, xd6.M0(2131744643, null), hl.T2(xd6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
