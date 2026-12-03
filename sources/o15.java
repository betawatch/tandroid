// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p15 b;
    public final /* synthetic */ u87 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ o15(p15 p15Var, u87 u87Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = p15Var;
        this.c = u87Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        u87 u87Var = this.c;
        p15 p15Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new o15(p15Var, u87Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                md2 md2Var = p15Var.c;
                if (u87.B0(u87Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new cw1(bundle));
                    break;
                } else {
                    md2Var.getDelegate().H(md2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
