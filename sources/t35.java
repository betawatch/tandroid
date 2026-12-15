// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u35 b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ TLRPC.TL_messageMediaGiveawayResults d;

    public /* synthetic */ t35(u35 u35Var, xa7 xa7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = u35Var;
        this.c = xa7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        xa7 xa7Var = this.c;
        u35 u35Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new t35(u35Var, xa7Var, tL_messageMediaGiveawayResults, (byte) 1));
                break;
            default:
                yd2 yd2Var = u35Var.c;
                if (xa7.B0(xa7Var.k) != (-tL_messageMediaGiveawayResults.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                    bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                    LaunchActivity.Q().presentFragment(new gw1(bundle));
                    break;
                } else {
                    yd2Var.getDelegate().N(yd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
