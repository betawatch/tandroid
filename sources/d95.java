// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e95 b;
    public final /* synthetic */ vh7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ d95(e95 e95Var, vh7 vh7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = e95Var;
        this.c = vh7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        vh7 vh7Var = this.c;
        e95 e95Var = this.b;
        switch (b) {
            case 0:
                an.h3(new d95(e95Var, vh7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                wf2 wf2Var = e95Var.c;
                if (vh7.E0(vh7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.R().presentFragment(new rx1(bundle));
                    break;
                } else {
                    wf2Var.getDelegate().H(wf2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
