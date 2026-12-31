// default package

import android.os.Bundle;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j25 b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ bgc d;

    public /* synthetic */ i25(j25 j25Var, z77 z77Var, bgc bgcVar, byte b) {
        this.a = b;
        this.b = j25Var;
        this.c = z77Var;
        this.d = bgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bgc bgcVar = this.d;
        z77 z77Var = this.c;
        j25 j25Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new i25(j25Var, z77Var, bgcVar, (byte) 1));
                break;
            default:
                hc2 hc2Var = j25Var.c;
                if (z77.E0(z77Var.k) != (-bgcVar.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", bgcVar.channel_id);
                    bundle.putInt("message_id", bgcVar.launch_msg_id);
                    LaunchActivity.R().presentFragment(new wu1(bundle));
                    break;
                } else {
                    hc2Var.getDelegate().G(hc2Var, bgcVar.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
