// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d95 b;
    public final /* synthetic */ hh7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ c95(d95 d95Var, hh7 hh7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = d95Var;
        this.c = hh7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        hh7 hh7Var = this.c;
        d95 d95Var = this.b;
        switch (b) {
            case 0:
                an.h3(new c95(d95Var, hh7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                vf2 vf2Var = d95Var.c;
                if (hh7.E0(hh7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.R().presentFragment(new qx1(bundle));
                    break;
                } else {
                    vf2Var.getDelegate().H(vf2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
