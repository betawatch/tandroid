// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i45 b;
    public final /* synthetic */ fc7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ h45(i45 i45Var, fc7 fc7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = i45Var;
        this.c = fc7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        fc7 fc7Var = this.c;
        i45 i45Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new h45(i45Var, fc7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                yd2 yd2Var = i45Var.c;
                if (fc7.E0(fc7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.R().presentFragment(new zv1(bundle));
                    break;
                } else {
                    yd2Var.getDelegate().L(yd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
