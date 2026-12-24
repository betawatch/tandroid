// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ u76(zv1 zv1Var, long j, TLRPC.Chat chat, byte b) {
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
                String str = LaunchActivity.G1;
                j41.b0(zv1Var).I(R.raw.stars_send, wi6.M0(2131744475, null), bm.W2(wi6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                j41.b0(zv1Var).I(R.raw.stars_send, wi6.M0(2131744475, null), bm.W2(wi6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
