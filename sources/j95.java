// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k95 b;
    public final /* synthetic */ fi7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ j95(k95 k95Var, fi7 fi7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = k95Var;
        this.c = fi7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        fi7 fi7Var = this.c;
        k95 k95Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new j95(k95Var, fi7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                eg2 eg2Var = k95Var.c;
                if (fi7.E0(fi7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.R().presentFragment(new yx1(bundle));
                    break;
                } else {
                    eg2Var.getDelegate().F(eg2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
