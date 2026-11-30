// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz4 b;
    public final /* synthetic */ y57 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ bz4(cz4 cz4Var, y57 y57Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = cz4Var;
        this.c = y57Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        y57 y57Var = this.c;
        cz4 cz4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new bz4(cz4Var, y57Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                ec2 ec2Var = cz4Var.c;
                if (y57.B0(y57Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new cv1(bundle));
                    break;
                } else {
                    ec2Var.getDelegate().H(ec2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
