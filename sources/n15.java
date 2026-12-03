// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o15 b;
    public final /* synthetic */ t87 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ n15(o15 o15Var, t87 t87Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = o15Var;
        this.c = t87Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        t87 t87Var = this.c;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new n15(o15Var, t87Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                ld2 ld2Var = o15Var.c;
                if (t87.B0(t87Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new bw1(bundle));
                    break;
                } else {
                    ld2Var.getDelegate().H(ld2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
