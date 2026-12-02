// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t05 b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ s05(t05 t05Var, z77 z77Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = t05Var;
        this.c = z77Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        z77 z77Var = this.c;
        t05 t05Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new s05(t05Var, z77Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                yc2 yc2Var = t05Var.c;
                if (z77.B0(z77Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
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
