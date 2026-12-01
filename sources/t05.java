// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u05 b;
    public final /* synthetic */ a87 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ t05(u05 u05Var, a87 a87Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = u05Var;
        this.c = a87Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        a87 a87Var = this.c;
        u05 u05Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new t05(u05Var, a87Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                yc2 yc2Var = u05Var.c;
                if (a87.B0(a87Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new ov1(bundle));
                    break;
                } else {
                    yc2Var.getDelegate().H(yc2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
