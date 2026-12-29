// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d55 b;
    public final /* synthetic */ dc7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ c55(d55 d55Var, dc7 dc7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = d55Var;
        this.c = dc7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        dc7 dc7Var = this.c;
        d55 d55Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new c55(d55Var, dc7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                pd2 pd2Var = d55Var.c;
                if (dc7.E0(dc7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.R().presentFragment(new yv1(bundle));
                    break;
                } else {
                    pd2Var.getDelegate().H(pd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
