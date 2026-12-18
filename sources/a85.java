// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b85 b;
    public final /* synthetic */ ug7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ a85(b85 b85Var, ug7 ug7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = b85Var;
        this.c = ug7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        ug7 ug7Var = this.c;
        b85 b85Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new a85(b85Var, ug7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                bf2 bf2Var = b85Var.c;
                if (ug7.B0(ug7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new zw1(bundle));
                    break;
                } else {
                    bf2Var.getDelegate().H(bf2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
